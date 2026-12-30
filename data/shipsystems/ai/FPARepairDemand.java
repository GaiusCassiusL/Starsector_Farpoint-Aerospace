package data.shipsystems.ai;

import com.fs.starfarer.api.combat.*;

/** Repairable damage used by Maintenance Field AI. */
public final class FPARepairDemand {
    private FPARepairDemand() {}

    public static float disabledEngineFraction(ShipAPI ship) {
        if (ship.getEngineController() == null) return 0f;
        float total = 0f, disabled = 0f;
        for (Object obj : ship.getEngineController().getShipEngines()) {
            ShipEngineControllerAPI.ShipEngineAPI engine = (ShipEngineControllerAPI.ShipEngineAPI) obj;
            if (engine == null || engine.isPermanentlyDisabled()) continue;
            float contribution = Math.max(0f, engine.getContribution());
            total += contribution;
            if (engine.isDisabled()) disabled += contribution;
        }
        return total > 0f ? disabled / total : 0f;
    }

    public static float disabledWeapons(ShipAPI ship) {
        float demand = 0f;
        for (Object obj : ship.getDisabledWeapons()) {
            WeaponAPI weapon = (WeaponAPI) obj;
            if (weapon == null || !weapon.isDisabled() || weapon.isPermanentlyDisabled()) continue;
            WeaponAPI.WeaponSize size = weapon.getSize();
            if (size == WeaponAPI.WeaponSize.LARGE) demand += 2f;
            else if (size == WeaponAPI.WeaponSize.MEDIUM) demand += 1f;
            else if (size == WeaponAPI.WeaponSize.SMALL) demand += 0.5f;
        }
        return demand;
    }
}
