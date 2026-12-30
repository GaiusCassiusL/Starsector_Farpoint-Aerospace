package data.shipsystems.scripts;

import java.awt.Color;

import com.fs.starfarer.api.combat.MutableShipStatsAPI;
import com.fs.starfarer.api.combat.ShipAPI;
import com.fs.starfarer.api.impl.combat.BaseShipSystemScript;

public class FPASurveyBurstStats extends BaseShipSystemScript {
    public static final float SPEED_BONUS = 40f;
    public static final float MANEUVER_BONUS = 75f;
    public static final float RANGE_BONUS = 10f;

    @Override
    public void apply(MutableShipStatsAPI stats, String id, State state, float effectLevel) {
        stats.getMaxSpeed().modifyFlat(id, SPEED_BONUS * effectLevel);
        stats.getAcceleration().modifyPercent(id, MANEUVER_BONUS * effectLevel);
        stats.getDeceleration().modifyPercent(id, MANEUVER_BONUS * effectLevel);
        stats.getTurnAcceleration().modifyPercent(id, MANEUVER_BONUS * effectLevel);
        stats.getMaxTurnRate().modifyPercent(id, MANEUVER_BONUS * effectLevel);

        stats.getEnergyWeaponRangeBonus().modifyPercent(id, RANGE_BONUS * effectLevel);
        stats.getBallisticWeaponRangeBonus().modifyPercent(id, RANGE_BONUS * effectLevel);
        stats.getMissileWeaponRangeBonus().modifyPercent(id, RANGE_BONUS * effectLevel);

        if (stats.getEntity() instanceof ShipAPI) {
            ShipAPI ship = (ShipAPI) stats.getEntity();
            ship.getEngineController().fadeToOtherColor(
                    this,
                    new Color(120, 210, 255, 255),
                    new Color(90, 170, 255, 80),
                    effectLevel,
                    0.55f);
            ship.setJitterUnder(
                    this,
                    new Color(90, 190, 255, 55),
                    effectLevel,
                    5,
                    0f,
                    4f + 7f * effectLevel);
        }
    }

    @Override
    public void unapply(MutableShipStatsAPI stats, String id) {
        stats.getMaxSpeed().unmodify(id);
        stats.getAcceleration().unmodify(id);
        stats.getDeceleration().unmodify(id);
        stats.getTurnAcceleration().unmodify(id);
        stats.getMaxTurnRate().unmodify(id);
        stats.getEnergyWeaponRangeBonus().unmodify(id);
        stats.getBallisticWeaponRangeBonus().unmodify(id);
        stats.getMissileWeaponRangeBonus().unmodify(id);
    }

    @Override
    public StatusData getStatusData(int index, State state, float effectLevel) {
        if (index == 0) return new StatusData("survey engines overdriven", false);
        if (index == 1) return new StatusData("+10% weapon range", false);
        return null;
    }
}
