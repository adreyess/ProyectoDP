import java.util.Iterator;
/**
 * Write a description of class PriorityEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PriorityEB extends ElectricBike
{
    public PriorityEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company, location, targetLocation, id, batteryCapacity);
    }
    
    @Override
    protected void notifyCompany(Dock dock){
       //No hace nada tal y como pide el enunciado
    }
    
    @Override
    public void calculateRechargingPosition(){
        Location nearestL = null;
        Dock bestD = null;
        int minDistance = Integer.MAX_VALUE;
        
        Iterator<BikeStation> iBS = this.getCompany().getAllBikeStations().iterator();
        
        while (iBS.hasNext()){
            BikeStation bs = iBS.next();
            
            if (!bs.getLocation().equals(this.getLocation()) && this.enoughBattery(bs.getLocation())){
                Iterator<Dock> iD = bs.getAllDocks().iterator();
                
                while(iD.hasNext()){
                    Dock d = iD.next();
                    
                    if (d instanceof PriorityDock && d.isFree()){
                        int dist = bs.getLocation().distance(this.getTargetLocation());
                        if (dist < minDistance){
                            minDistance = d.getChargingSpeed();
                            nearestL = bs.getLocation();
                            bestD = d;
                        }
                    }
                }
            }
        }
        
        
        this.setRechargingDock(bestD);
        this.setRechargingLocation(nearestL);    
    }
}