import java.util.Iterator;
/**
 * Write a description of class CommonEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CommonEB extends ElectricBike
{
    public CommonEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company, location, targetLocation, id, batteryCapacity);
    }
    
    @Override
    public void calculateRechargingPosition(){
        Location nearestL = null;
        Dock bestD = null;
        int cheapest = EBikeDemo.MAX_X + EBikeDemo.MAX_Y; 
        
        Iterator<BikeStation> iBS = this.getCompany().getAllBikeStations().iterator();
        
        while (iBS.hasNext()){
            BikeStation bs = iBS.next();
            
            if (!bs.getLocation().equals(this.getLocation()) && this.enoughBattery(bs.getLocation())){
                Iterator<Dock> iD = bs.getAllDocks().iterator();
                Dock validD = null;
                
                while(iD.hasNext() && validD == null){
                    Dock d = iD.next();
                    
                    if (d instanceof StandardDock && d.isFree()){
                        validD = d;
                    }
                }
                if (validD != null){
                    int d1 = this.getLocation().distance(bs.getLocation());
                    int d2 = this.getLocation().distance(this.getTargetLocation());
                    cheapest = d1 + d2;
                    nearestL = bs.getLocation();
                    bestD = validD;
                }
            }
        }
        
        
        this.setRechargingDock(bestD);
        this.setRechargingLocation(nearestL);    
    }
}