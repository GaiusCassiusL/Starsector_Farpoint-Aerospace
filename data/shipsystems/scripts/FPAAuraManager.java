package data.shipsystems.scripts;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.fs.starfarer.api.combat.BaseEveryFrameCombatPlugin;
import com.fs.starfarer.api.combat.CombatEngineAPI;
import com.fs.starfarer.api.combat.MutableShipStatsAPI;
import com.fs.starfarer.api.combat.ShipAPI;
import com.fs.starfarer.api.input.InputEventAPI;

/** Shared per-combat manager for overlapping Maintenance Fields. */
public class FPAAuraManager extends BaseEveryFrameCombatPlugin {
    public static final float MAINTENANCE_RANGE = 1100f;
    private static final float EVALUATION_INTERVAL = 0.15f;

    private static final String MAINTENANCE_ID = "fpa_maintenance_field_shared";
    private static final Object MAINTENANCE_JITTER_KEY = new Object();

    private static final float ALLY_DAMAGE_REDUCTION = 10f;
    private static final float SELF_DAMAGE_REDUCTION = 15f;
    private static final float ALLY_REPAIR_REDUCTION = 30f;
    private static final float SELF_REPAIR_REDUCTION = 40f;

    private static final String MANAGER_KEY = "fpa_support_aura_manager";
    private final Map maintenanceSources = new HashMap();
    private final Map maintenanceApplied = new HashMap();
    private final CombatEngineAPI engineRef;
    private float evaluationElapsed = EVALUATION_INTERVAL;

    private FPAAuraManager(CombatEngineAPI engine) {
        engineRef = engine;
    }

    private static FPAAuraManager getManager(CombatEngineAPI engine, boolean create) {
        if (engine == null || engine.isCombatOver()) return null;
        FPAAuraManager manager = (FPAAuraManager) engine.getCustomData().get(MANAGER_KEY);
        if (manager == null && create) {
            manager = new FPAAuraManager(engine);
            engine.getCustomData().put(MANAGER_KEY, manager);
            engine.addPlugin(manager);
        }
        return manager;
    }

    public static void setMaintenanceSource(CombatEngineAPI engine, ShipAPI source, float level) {
        if (source == null) return;
        FPAAuraManager manager = getManager(engine, level > 0f);
        if (manager == null) return;
        if (level <= 0f) manager.maintenanceSources.remove(source);
        else manager.maintenanceSources.put(source, Float.valueOf(level));
    }

    public static void removeMaintenanceSource(CombatEngineAPI engine, ShipAPI source) {
        setMaintenanceSource(engine, source, 0f);
    }

    private static float distanceSq(ShipAPI a, ShipAPI b) {
        float dx = a.getLocation().x - b.getLocation().x;
        float dy = a.getLocation().y - b.getLocation().y;
        return dx * dx + dy * dy;
    }

    private void prune(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ShipAPI source = (ShipAPI) entry.getKey();
            if (source == null || !source.isAlive() || source.isHulk() || !engineRef.isEntityInPlay(source)) it.remove();
        }
    }

    private float[] strongestMaintenance(ShipAPI target) {
        float damage = 0f;
        float repair = 0f;
        Iterator it = maintenanceSources.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ShipAPI source = (ShipAPI) entry.getKey();
            if (source.getOwner() != target.getOwner()) continue;
            if (source != target && distanceSq(source, target) > MAINTENANCE_RANGE * MAINTENANCE_RANGE) continue;
            float level = ((Float) entry.getValue()).floatValue();
            damage = Math.max(damage, (source == target ? SELF_DAMAGE_REDUCTION : ALLY_DAMAGE_REDUCTION) * level);
            repair = Math.max(repair, (source == target ? SELF_REPAIR_REDUCTION : ALLY_REPAIR_REDUCTION) * level);
        }
        return new float[] { damage, repair };
    }

    private static void applyMaintenanceStats(ShipAPI ship, float damageReduction, float repairReduction) {
        MutableShipStatsAPI s = ship.getMutableStats();
        if (damageReduction <= 0f && repairReduction <= 0f) {
            s.getHullDamageTakenMult().unmodify(MAINTENANCE_ID);
            s.getArmorDamageTakenMult().unmodify(MAINTENANCE_ID);
            s.getWeaponDamageTakenMult().unmodify(MAINTENANCE_ID);
            s.getEngineDamageTakenMult().unmodify(MAINTENANCE_ID);
            s.getCombatWeaponRepairTimeMult().unmodify(MAINTENANCE_ID);
            s.getCombatEngineRepairTimeMult().unmodify(MAINTENANCE_ID);
            return;
        }
        float damageMult = 1f - damageReduction * 0.01f;
        float repairMult = 1f - repairReduction * 0.01f;
        s.getHullDamageTakenMult().modifyMult(MAINTENANCE_ID, damageMult);
        s.getArmorDamageTakenMult().modifyMult(MAINTENANCE_ID, damageMult);
        s.getWeaponDamageTakenMult().modifyMult(MAINTENANCE_ID, damageMult);
        s.getEngineDamageTakenMult().modifyMult(MAINTENANCE_ID, damageMult);
        s.getCombatWeaponRepairTimeMult().modifyMult(MAINTENANCE_ID, repairMult);
        s.getCombatEngineRepairTimeMult().modifyMult(MAINTENANCE_ID, repairMult);
    }

    // A retreating ship can disappear from getShips() while still alive.
    // Clear modifiers using the previous recipients, including departed ships.
    private void clearInactive(boolean clearAll) {
        Iterator it = maintenanceApplied.keySet().iterator();
        while (it.hasNext()) {
            ShipAPI ship = (ShipAPI) it.next();
            if (!clearAll && engineRef.isEntityInPlay(ship) && ship.isAlive() && !ship.isHulk()) continue;
            applyMaintenanceStats(ship, 0f, 0f);
            it.remove();
        }
    }

    private void evaluateAuras() {
        prune(maintenanceSources);
        clearInactive(maintenanceSources.isEmpty());
        if (maintenanceSources.isEmpty()) return;

        for (Object obj : engineRef.getShips()) {
            ShipAPI ship = (ShipAPI) obj;
            if (ship == null || !ship.isAlive() || ship.isHulk() || ship.isFighter()) continue;
            float[] values = strongestMaintenance(ship);
            if (values[0] > 0f || values[1] > 0f) {
                applyMaintenanceStats(ship, values[0], values[1]);
                maintenanceApplied.put(ship, values);
            } else if (maintenanceApplied.remove(ship) != null) {
                applyMaintenanceStats(ship, 0f, 0f);
            }
        }
    }

    private void renderAuraFeedback() {
        Iterator mit = maintenanceApplied.entrySet().iterator();
        while (mit.hasNext()) {
            Map.Entry entry = (Map.Entry) mit.next();
            ShipAPI ship = (ShipAPI) entry.getKey();
            if (ship == null || !ship.isAlive()) continue;
            float[] values = (float[]) entry.getValue();
            float level = Math.max(values[0] / SELF_DAMAGE_REDUCTION, values[1] / SELF_REPAIR_REDUCTION);
            ship.setJitterUnder(MAINTENANCE_JITTER_KEY, new Color(110, 255, 190, 38), level, 3, 0f, 5f);
        }
    }

    @Override
    public void advance(float amount, List<InputEventAPI> events) {
        if (engineRef.isCombatOver()) {
            clearInactive(true);
            maintenanceSources.clear();
            engineRef.getCustomData().remove(MANAGER_KEY);
            engineRef.removePlugin(this);
            return;
        }
        evaluationElapsed += amount;
        if (evaluationElapsed >= EVALUATION_INTERVAL) {
            evaluationElapsed = 0f;
            evaluateAuras();
        }
        renderAuraFeedback();
    }
}
