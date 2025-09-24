import java.util.EnumSet;
import enums.SpotFeature;
import enums.SpotType;
public class HeavyVehicleSpot extends ParkingSpot {
    public HeavyVehicleSpot(
            int floorNumber,
            int spotNumber,
            EnumSet<SpotFeature> features
    ) {
        super(floorNumber, spotNumber, SpotType.HEAVY_VEHICLE, features);
    }
}
