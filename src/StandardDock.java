
/**
 * Write a description of class StandardDock here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StandardDock extends Dock {
    public StandardDock(String id, int speed, float fee){
        super(id, speed, fee);
    }
    
    @Override
    protected boolean isCompatible(ElectricBike bike){
        return bike instanceof CommonEB || bike instanceof UrbanEB;
    }
}