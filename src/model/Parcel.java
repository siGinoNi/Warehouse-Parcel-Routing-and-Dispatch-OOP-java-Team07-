public class Parcel {
    final int id;
    final int weightKg;
    final int zone, bay, slot;
    private ParcelStatus status;
    private Vehicle assignedVehicle;

    public Parcel(int id, int weightKg){
        if(id <= 0 || weightKg <= 0){
            throw new IllegalArgumentException("Parcel id and weight must be positive integers.");
        }

        this.id = id;
        this.weightKg = weightKg;
        this.status = ParcelStatus.STORAGE;
    }
    public int getId() {
        return id;
    }
    public int getWeightKg() {
        return weightKg;
    }
    public ParcelStatus getStatus() {
        return status;
    }
    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }
    public void setStatus(ParcelStatus status) {
        this.status = status;
    }
    public void setAssignedVehicle(Vehicle assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }
    @Override
    public String toString() {
        return "Parcel ID:" + id + " | Weight: " + weightKg + "kg | Status:" + status;
    }
}
