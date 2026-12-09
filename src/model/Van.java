//sayup tu ang previous Vehicle.java instead of Van.java 

public class Van extends Vehicle {

    public Van(int vehicleId) {
        super(vehicleId);
    }

    @Override
    public int getCapacity() {
        return 100;
    }
}
