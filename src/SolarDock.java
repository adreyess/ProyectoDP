
/**
 * Write a description of class SolarDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SolarDock extends Dock
{
    public SolarDock(String id, int speed, float fee){
        super(id, speed, fee);
    }
    
    @Override
    public boolean isCompatible(ElectricBike bike){
        return bike instanceof UrbanEB;
    }
    
    @Override
    public float calculatePrice(int wh){
        return super.calculatePrice(wh) * 0.90f;
    }
}