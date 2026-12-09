package Dispatch; // BRANCH TEST

import model.*;
import model.GUI.Warehouse;
import Exception.*;
import java.util.ArrayList;

public class WarehouseDispatch {
    private Warehouse warehouse;
    private ArrayList<Vehicle> vehicles;

    public WarehouseDispatch(Warehouse warehouse) {
        this.warehouse = warehouse;
        this.vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null.");
        }

        for (Vehicle existing : vehicles) {
            if (existing.getVehicleId() == vehicle.getVehicleId()) {
                throw new IllegalArgumentException("Vehicle ID already exists.");
            }
        }

        vehicles.add(vehicle);
    }
}
