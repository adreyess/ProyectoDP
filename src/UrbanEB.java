import java.util.Iterator;
/**
 * Write a description of class UrbanEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UrbanEB extends ElectricBike
{
    public UrbanEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company, location, targetLocation, id, batteryCapacity);
    }
        
    @Override
    public void calculateRechargingPosition(){
        Location nearestL = null;
        Dock bestD = null;
        float minFee = Float.MAX_VALUE;
        
        Iterator<BikeStation> iBS = this.getCompany().getAllBikeStations().iterator();
        
        while (iBS.hasNext()){
            BikeStation bs = iBS.next();
            
            if (!bs.getLocation().equals(this.getLocation()) && this.enoughBattery(bs.getLocation())){
                Iterator<Dock> iD = bs.getAllDocks().iterator();
                
                while(iD.hasNext()){
                    Dock d = iD.next();
                    
                    if ((d instanceof SolarDock || d instanceof StandardDock) && d.isFree()){
                        if (d.getChargingFee() < minFee){
                            minFee = d.getChargingFee();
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