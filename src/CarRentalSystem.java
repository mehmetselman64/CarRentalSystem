import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class CarRentalSystem {
    private static List<Vehicle> vehicles = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        runMenu();
    }

    private static void runMenu() {
        int choice;
        do {
            System.out.println("\n====== ARAÇ KİRALAMA SİSTEMİ ======");
            System.out.println("1. Araç Ekle");
            System.out.println("2. Müşteri Ekle");
            System.out.println("3. Araç Kirala");
            System.out.println("4. Araç İade Et");
            System.out.println("5. Araçları Listele");
            System.out.println("6. Müşterileri Listele");
            System.out.println("7. Müşteri Kiralık Araçlarını Göster");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Sayı girin: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> addCustomer();
                case 3 -> rentVehicle();
                case 4 -> returnVehicle();
                case 5 -> listVehicles();
                case 6 -> listCustomers();
                case 7 -> listCustomerVehicles();
                case 0 -> System.out.println("Sistemden çıkılıyor...");
                default -> System.out.println("Geçersiz seçim!");
            }
        } while (choice != 0);
    }

    private static void addVehicle() {
        System.out.print("Araç türü (1: Araba, 2: Motosiklet): ");
        int type = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Plaka: ");
        String plate = scanner.nextLine();

        Vehicle v = (type == 1) ? new Car(model, plate) : new Motorcycle(model, plate);
        vehicles.add(v);
        System.out.println("Araç eklendi: " + v.getDetails());
    }

    private static void addCustomer() {
        System.out.print("Müşteri ID: ");
        String id = scanner.nextLine();
        System.out.print("Müşteri Adı: ");
        String name = scanner.nextLine();
        customers.add(new Customer(id, name));
        System.out.println("Müşteri eklendi: " + name);
    }

    private static void rentVehicle() {
        System.out.print("Müşteri ID: ");
        String id = scanner.nextLine();
        Customer c = findCustomerById(id);
        if (c == null) {
            System.out.println("Müşteri bulunamadı.");
            return;
        }

        listVehicles();
        System.out.print("Kiralanacak aracın plakası: ");
        String plate = scanner.nextLine();
        Vehicle v = findVehicleByPlate(plate);
        if (v == null) {
            System.out.println("Araç bulunamadı.");
            return;
        }

        c.rentVehicle(v);
    }

    private static void returnVehicle() {
        System.out.print("Müşteri ID: ");
        String id = scanner.nextLine();
        Customer c = findCustomerById(id);
        if (c == null) {
            System.out.println("Müşteri bulunamadı.");
            return;
        }

        System.out.print("İade edilecek aracın plakası: ");
        String plate = scanner.nextLine();
        Vehicle v = findVehicleByPlate(plate);
        if (v == null) {
            System.out.println("Araç bulunamadı.");
            return;
        }

        System.out.print("Kiralama süresi (gün): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Sayı girin: ");
            scanner.next();
        }
        int days = scanner.nextInt();
        scanner.nextLine();

        c.returnVehicle(v, days);
    }

    private static void listVehicles() {
        System.out.println("\n--- ARAÇ LİSTESİ ---");
        if (vehicles.isEmpty()) {
            System.out.println("(boş)");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails() + (v.isRented() ? " [KİRALANMIŞ]" : " [UYGUN]"));
        }
    }

    private static void listCustomers() {
        System.out.println("\n--- MÜŞTERİ LİSTESİ ---");
        if (customers.isEmpty()) { System.out.println("(boş)"); return; }
        for (Customer c : customers) {
            System.out.println("ID: " + c.getId() + " | İsim: " + c.getName());
        }
    }

    private static void listCustomerVehicles() {
        System.out.print("Müşteri ID: ");
        String id = scanner.nextLine();
        Customer c = findCustomerById(id);
        if (c != null) c.listRentedVehicles();
        else System.out.println("Müşteri bulunamadı.");
    }

    private static Vehicle findVehicleByPlate(String plate) {
        for (Vehicle v : vehicles)
            if (v.getPlate().equalsIgnoreCase(plate)) return v;
        return null;
    }

    private static Customer findCustomerById(String id) {
        for (Customer c : customers)
            if (c.getId().equalsIgnoreCase(id)) return c;
        return null;
    }
}
