package Dispatch;

import model.*;
import Exception.*;

public class Dispatcher {

    private String dispatcherName;
    private WarehouseDispatch dispatchSystem;

    public Dispatcher(String dispatcherName,
                      WarehouseDispatch dispatchSystem) {

        this.dispatcherName = dispatcherName;
        this.dispatchSystem = dispatchSystem;
    }

    public String getDispatcherName() {
        return dispatcherName;
    }

    public void registerParcel(int parcelID, int weight)
            throws InvalidParcelException {

        dispatchSystem.registerParcel(parcelID, weight);
    }

    public void assignParcel(int parcelID, Vehicle vehicle)
            throws InvalidParcelException,
                   CapacityExceededException {

        dispatchSystem.assignParcel(parcelID, vehicle);
    }

    public void reassignParcel(int parcelID, Vehicle newVehicle)
            throws InvalidParcelException,
                   CapacityExceededException {

        dispatchSystem.reassignParcel(parcelID, newVehicle);
    }

    public void dispatchVehicle(Vehicle vehicle)
            throws InvalidParcelException {

        dispatchSystem.dispatchVehicle(vehicle);
    }
}
