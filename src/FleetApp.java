import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void run() {
        boolean work = true;

        while (work) {
            System.out.println("""
                    1. Print vehicles
                    2. Add car
                    3. Add bus
                    4. Total insurance
                    5. Service all
                    6. Exit
                    """);

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> print();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> insurance();
                case 5 -> service();
                case 6 -> work = false;
            }
        }
    }

    private void print() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles");
        }
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private void addCar() {
        System.out.print("Model: ");
        String m = sc.next();
        System.out.print("Year: ");
        int y = sc.nextInt();
        System.out.print("Price: ");
        double p = sc.nextDouble();
        System.out.print("Doors: ");
        int d = sc.nextInt();

        vehicles.add(new Car(m, y, p, d));
    }

    private void addBus() {
        System.out.print("Model: ");
        String m = sc.next();
        System.out.print("Year: ");
        int y = sc.nextInt();
        System.out.print("Price: ");
        double p = sc.nextDouble();
        System.out.print("Capacity: ");
        int c = sc.nextInt();

        vehicles.add(new Bus(m, y, p, c));
    }

    private void insurance() {
        double sum = 0;
        for (Vehicle v : vehicles) {
            sum += v.calculateInsuranceFee();
        }
        System.out.println("Total insurance: " + sum);
    }

    private void service() {
        for (Vehicle v : vehicles) {
            ((Servicable) v).performService();
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
