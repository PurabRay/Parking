package allocation;

import enums.SpotType;
import model.Floor;
import model.gate.EntryGate;
import model.spot.ParkingSpot;

import java.util.List;

public interface AllocationStrategy {
    void initialize(List<Floor> floors, List<EntryGate> entryGates);

    ParkingSpot findAndAllocateSpot(SpotType spotType, EntryGate entryGate);

    void freeSpot(ParkingSpot spot);
}
