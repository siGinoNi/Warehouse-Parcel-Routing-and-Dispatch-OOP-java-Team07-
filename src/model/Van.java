

public class Van extends Vehicle {

    public Van(String id) {
        super(id);
    }

    @Override
    public int getCapacity() {
        return 100;
    }
}
