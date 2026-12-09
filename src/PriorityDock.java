
/**
 * Write a description of class PriorityDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PriorityDock extends Dock
{
    public PriorityDock(String id, int speed, float fee){
        super(id, speed, fee);
    }
    
    @Override
    public boolean isCompatible(ElectricBike bike){
        return bike instanceof PriorityEB;
    }
}