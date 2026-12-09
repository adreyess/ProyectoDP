import java.util.Iterator;

/**
 * Write a description of class PremiumEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PremiumEB extends ElectricBike
{
    public PremiumEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company, location, targetLocation, id, batteryCapacity);
    }
    
    @Override
    public void calculateRechargingPosition(){
        Location nearestL = null;
        Dock bestD = null;
        float maxSpeed = -1;
        
        Iterator<BikeStation> iBS = this.getCompany().getAllBikeStations().iterator();
        
        while (iBS.hasNext()){
            BikeStation bs = iBS.next();
            
            if (!bs.getLocation().equals(this.getLocation()) && this.enoughBattery(bs.getLocation())){
                Iterator<Dock> iD = bs.getAllDocks().iterator();
                
                while(iD.hasNext()){
                    Dock d = iD.next();
                    
                    if (d instanceof UltraFastDock && d.isFree()){
                        if (d.getChargingSpeed() > maxSpeed){
                            maxSpeed = d.getChargingSpeed();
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