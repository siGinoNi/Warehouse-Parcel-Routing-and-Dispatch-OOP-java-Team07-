public class Truck extends Vehicle{
  public Truck(int vehicleId){
    super(vehicleId);
  }
  @Override
  public int getCapacity(){
    return 300;
  }
}
