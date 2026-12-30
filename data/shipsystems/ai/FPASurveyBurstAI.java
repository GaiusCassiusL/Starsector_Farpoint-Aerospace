package data.shipsystems.ai;

import org.lwjgl.util.vector.Vector2f;
import com.fs.starfarer.api.combat.*;
import com.fs.starfarer.api.util.IntervalUtil;

/** Uses Survey Burst as a combined repositioning and fire-control window. */
public class FPASurveyBurstAI implements ShipSystemAIScript {
    private ShipAPI ship; private ShipSystemAPI system; private CombatEngineAPI engine;
    private final IntervalUtil interval=new IntervalUtil(0.20f,0.35f);
    public void init(ShipAPI ship, ShipSystemAPI system, ShipwideAIFlags flags, CombatEngineAPI engine){this.ship=ship;this.system=system;this.engine=engine;}
    private float distSq(ShipAPI a, ShipAPI b){float dx=a.getLocation().x-b.getLocation().x,dy=a.getLocation().y-b.getLocation().y;return dx*dx+dy*dy;}
    private boolean hasDangerVector(Vector2f v){return v!=null&&(v.x*v.x+v.y*v.y)>0.0001f;}
    public void advance(float amount, Vector2f missileDangerDir, Vector2f collisionDangerDir, ShipAPI target){
        if(ship==null||system==null||!ship.isAlive()||system.isActive()||system.isCoolingDown())return;
        interval.advance(amount); if(!interval.intervalElapsed())return;
        ShipAPI t=target!=null?target:ship.getShipTarget();
        boolean hostile=t!=null&&t.isAlive()&&t.getOwner()!=ship.getOwner();
        float d=hostile?distSq(ship,t):Float.MAX_VALUE;
        boolean fireControlWindow=hostile&&d<=1450f*1450f&&d>=650f*650f&&ship.getFluxLevel()<=0.75f;
        boolean reposition=hostile&&d<=900f*900f&&ship.getFluxLevel()>=0.45f;
        boolean danger=hasDangerVector(missileDangerDir)||hasDangerVector(collisionDangerDir);
        if(fireControlWindow||reposition||danger)ship.useSystem();
    }
}
