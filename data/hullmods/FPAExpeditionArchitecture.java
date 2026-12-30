package data.hullmods;

import com.fs.starfarer.api.combat.MutableShipStatsAPI;
import com.fs.starfarer.api.combat.ShipAPI.HullSize;
import com.fs.starfarer.api.impl.hullmods.BaseLogisticsHullMod;

/**
 * Farpoint's common long-duration expedition architecture.
 *
 * It intentionally provides no planetary survey-cost reduction. Dedicated survey
 * hulls retain vanilla Surveying Equipment separately.
 */
public class FPAExpeditionArchitecture extends BaseLogisticsHullMod {

    public static final float FUEL_USE_REDUCTION = 5f;
    public static final float MAINTENANCE_REDUCTION = 5f;
    public static final float SENSOR_PROFILE_REDUCTION = 10f;

    @Override
    public void applyEffectsBeforeShipCreation(HullSize hullSize, MutableShipStatsAPI stats, String id) {
        stats.getFuelUseMod().modifyMult(id, 1f - FUEL_USE_REDUCTION / 100f);
        stats.getSuppliesPerMonth().modifyMult(id, 1f - MAINTENANCE_REDUCTION / 100f);
        stats.getSensorProfile().modifyMult(id, 1f - SENSOR_PROFILE_REDUCTION / 100f);
    }

    @Override
    public String getDescriptionParam(int index, HullSize hullSize) {
        if (index == 0) return "" + (int) FUEL_USE_REDUCTION + "%";
        if (index == 1) return "" + (int) MAINTENANCE_REDUCTION + "%";
        if (index == 2) return "" + (int) SENSOR_PROFILE_REDUCTION + "%";
        return null;
    }
}
