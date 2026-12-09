public abstract class Vehicle {
    private final int vehicleId;
    private int currentLoad = 0;

    public Vehicle(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public abstract int getCapacity();

    public synchronized int getCurrentLoad() {
        return currentLoad;
    }

    public synchronized void addLoad(int weight)
            throws CapacityExceededException {
        if (weight <= 0 || currentLoad + weight > getCapacity()) {
            throw new CapacityExceededException(
                "Vehicle " + vehicleId + " capacity exceeded."
            );
        }

        currentLoad += weight;
    }

    public synchronized void removeLoad(int weight) {
        if (weight <= 0 || weight > currentLoad) {
            throw new IllegalArgumentException("Invalid load amount.");
        }

        currentLoad -= weight;
    }

    public synchronized int getAvailableCapacity() {
        return getCapacity() - currentLoad;
    }
}
