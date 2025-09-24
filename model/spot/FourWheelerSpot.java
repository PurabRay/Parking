package model.spot;
import java.util.EnumSet;
import enums.SpotFeature;
import enums.SpotType;
public class FourWheelerSpot extends ParkingSpot{
    public FourWheelerSpot(
            int floorNumber,
            int spotNumber,
            EnumSet<SpotFeature> features
    ){
        super(floorNumber, spotNumber, SpotType.FOUR_WHEELER, features);
    }
}
