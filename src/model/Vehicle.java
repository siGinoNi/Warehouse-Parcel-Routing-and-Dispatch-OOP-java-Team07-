public abstract class Vehicle {
  private final int vehicleId;
  private int currentLoad = 0;

  public Vehicle(int vehicleId){
    this.vehicleId = vehicleId;
  }
  public int getVehicleId(){
    return vehicleId;
  }
  public abstract int getCapacity();
  public synchronized int getCurrentLoad(){
    return currentLoad;
  }
  public synchronized void addLoad(int weight)
    throws CapacityExceededException{
      if (weight <= 0 || currentLoad + weight > getCapacity()){
        throw new CapacityExceededException("Vehicle" + vehicledId + "Capacity Exceeded.");
      }
      currentLoad += weight;
      if(currentLoad < 0){
        currentLoad = 0;
      }
    }
  public synchronized int getAvailableCapacity(){
    return getCapacity() - currentLoad;
  }
}
