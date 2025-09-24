package model.spot;

import enums.SpotFeature;
import enums.SpotType;

import java.util.EnumSet;

public class TwoWheelerSpot extends ParkingSpot{
    public TwoWheelerSpot(
            int floorNumber,
            int spotNumber,
            EnumSet<SpotFeature> features
    ){
        super(floorNumber, spotNumber, SpotType.TWO_WHEELER, features);
    }
}