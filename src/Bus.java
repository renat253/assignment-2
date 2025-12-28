public class Bus extends Vehicle implements Servicable {

    private int capacity;

    public Bus(String model, int year, double price, int capacity) {
        super(model, year, price);
        this.capacity = capacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return basePrice * 0.08;
    }

    @Override
    public void performService() {
        System.out.println("Bus service for " + model);
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }
}
