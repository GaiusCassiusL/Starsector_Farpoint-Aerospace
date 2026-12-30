package data.shipsystems.ai;

import org.lwjgl.util.vector.Vector2f;
import com.fs.starfarer.api.combat.*;
import com.fs.starfarer.api.util.IntervalUtil;

public class FPAMaintenanceFieldAI implements ShipSystemAIScript {
    private ShipAPI ship;
    private ShipSystemAPI system;
    private CombatEngineAPI engine;
    private final IntervalUtil interval = new IntervalUtil(0.25f, 0.45f);
    private static final float RANGE = 1100f;

    public void init(ShipAPI ship, ShipSystemAPI system, ShipwideAIFlags flags, CombatEngineAPI engine) {
        this.ship = ship; this.system = system; this.engine = engine;
    }

    private boolean targetClose(ShipAPI target, ShipAPI from, float range) {
        if (target == null || from == null || !target.isAlive()) return false;
        float dx = target.getLocation().x - from.getLocation().x;
        float dy = target.getLocation().y - from.getLocation().y;
        return dx * dx + dy * dy <= range * range;
    }

    private boolean allyUnderPressure(ShipAPI ally) {
        if (ally == null || ally.getFluxTracker().isOverloadedOrVenting()) return true;
        ShipAPI t = ally.getShipTarget();
        if (t != null && t.isAlive() && t.getOwner() != ally.getOwner() && targetClose(t, ally, 1600f)) return true;
        return ally.getFluxLevel() >= 0.55f;
    }

    private boolean hasDangerVector(Vector2f v) {
        return v != null && (v.x * v.x + v.y * v.y) > 0.0001f;
    }

    public void advance(float amount, Vector2f missileDangerDir, Vector2f collisionDangerDir, ShipAPI target) {
        if (ship == null || system == null || engine == null || !ship.isAlive()) return;
        if (system.isActive() || system.isCoolingDown()) return;
        interval.advance(amount); if (!interval.intervalElapsed()) return;

        float hullDamage = 1f - ship.getHullLevel();
        float selfWeaponDemand = FPARepairDemand.disabledWeapons(ship);
        float selfDisabledPropulsion = FPARepairDemand.disabledEngineFraction(ship);
        float hardFlux = ship.getFluxTracker().getHardFlux() / Math.max(1f, ship.getMaxFlux());
        boolean underPressure = hasDangerVector(missileDangerDir) || hasDangerVector(collisionDangerDir) || targetClose(target, ship, 1400f);

        // Existing hull damage is not repairable by this system. It only raises urgency
        // when the ship is currently under pressure; repairable hardware damage always counts.
        float selfRepairDemand = selfWeaponDemand * 0.15f + selfDisabledPropulsion * 0.45f;
        float pressureDamageNeed = underPressure ? hullDamage * 1.2f : 0f;
        boolean selfCritical = selfRepairDemand >= 0.30f || pressureDamageNeed >= 0.35f ||
                (hardFlux >= 0.60f && underPressure && (hullDamage >= 0.08f || selfRepairDemand > 0f));

        float allyRepairDemand = 0f;
        float threatenedDamageScore = 0f;
        for (Object obj : engine.getShips()) {
            ShipAPI ally = (ShipAPI) obj;
            if (ally == null || ally == ship || !ally.isAlive() || ally.isFighter() || ally.getOwner() != ship.getOwner()) continue;
            if (!targetClose(ally, ship, RANGE)) continue;
            allyRepairDemand += FPARepairDemand.disabledWeapons(ally);
            allyRepairDemand += FPARepairDemand.disabledEngineFraction(ally) * 2f;
            if (ally.getHullLevel() < 0.82f && allyUnderPressure(ally)) threatenedDamageScore += 1f;
        }

        if (selfCritical || allyRepairDemand >= 2f ||
                (allyRepairDemand >= 1f && threatenedDamageScore >= 1f) || threatenedDamageScore >= 2f) {
            ship.useSystem();
        }
    }
}
