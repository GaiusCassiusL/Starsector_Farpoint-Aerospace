package data.shipsystems.scripts;

import java.awt.Color;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.combat.MutableShipStatsAPI;
import com.fs.starfarer.api.combat.ShipAPI;
import com.fs.starfarer.api.impl.combat.BaseShipSystemScript;

public class FPAMaintenanceFieldStats extends BaseShipSystemScript {
    @Override
    public void apply(MutableShipStatsAPI stats, String id, State state, float effectLevel) {
        if (!(stats.getEntity() instanceof ShipAPI)) return;
        ShipAPI source = (ShipAPI) stats.getEntity();
        FPAAuraManager.setMaintenanceSource(Global.getCombatEngine(), source, effectLevel);
        source.setJitter(this, new Color(135, 255, 205, 65), effectLevel, 4, 0f, 6f);
    }

    @Override
    public void unapply(MutableShipStatsAPI stats, String id) {
        if (!(stats.getEntity() instanceof ShipAPI)) return;
        FPAAuraManager.removeMaintenanceSource(Global.getCombatEngine(), (ShipAPI) stats.getEntity());
    }

    @Override
    public StatusData getStatusData(int index, State state, float effectLevel) {
        if (index == 0) return new StatusData("maintenance field active", false);
        if (index == 1) return new StatusData("nearby allies under repair support (non-stacking)", false);
        return null;
    }
}
