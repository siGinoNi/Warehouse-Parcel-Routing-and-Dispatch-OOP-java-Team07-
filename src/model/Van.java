public abstract class Vehicle {
    protected String vehicleId;
    protected int currentLoad;

    public Vehicle(String vehicleId) {
        this.vehicleId = vehicleId;
        this.currentLoad = 0;
    }

    public abstract int getCapacity();

    public String getVehicleId() {
        return vehicleId;
    }

    public int getCurrentLoad() {
        return currentLoad;
    }

    public boolean canAccept(int weight) {
        return currentLoad + weight <= getCapacity();
    }
}
