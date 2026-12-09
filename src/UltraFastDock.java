
/**
 * Write a description of class UltraFastDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UltraFastDock extends Dock
{
    public UltraFastDock(String id, int speed, float fee){
        super(id, speed, fee);
    }
    
    @Override
    public boolean isCompatible(ElectricBike bike){
        return bike instanceof PremiumEB;
    }
    
    @Override
    public float calculatePrice(int wh){
        return super.calculatePrice(wh) * 1.10f; 
    }
}