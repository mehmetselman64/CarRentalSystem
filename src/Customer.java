import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String id;
    private String name;
    private List<Vehicle> rentedVehicles = new ArrayList<>();

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void rentVehicle(Vehicle v) {
        if (!v.isRented()) {
            v.rent();
            rentedVehicles.add(v);
            System.out.println(name + " aracı kiraladı.");
        } else {
            System.out.println("Bu araç zaten kiralanmış.");
        }
    }

    public void returnVehicle(Vehicle v, int days) {
        if (rentedVehicles.contains(v)) {
            v.returnVehicle();
            rentedVehicles.remove(v);
            double fee = v.calculateRentalFee(days);
            System.out.println("Toplam ücret: " + fee + " TL");
        } else {
            System.out.println("Bu aracı kiralamamışsınız.");
        }
    }

    public void listRentedVehicles() {
        if (rentedVehicles.isEmpty()) {
            System.out.println(name + " şu anda araç kiralamamış.");
        } else {
            System.out.println(name + " tarafından kiralanan araçlar:");
            for (Vehicle v : rentedVehicles) {
                System.out.println(" - " + v.getDetails());
            }
        }
    }
}
