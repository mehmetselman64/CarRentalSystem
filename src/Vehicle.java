
public abstract class Vehicle {

    private String model;
    private String plate;
    private boolean isRented;

    public Vehicle(String model, String plate) {
        this.model = model;
        this.plate = plate;
        this.isRented = false;
    }


    public String getModel() {
        return model;
    }
    public String getPlate() {
        return plate;
    }
    public boolean isRented() {
        return isRented;
    }

    public void rent() {
        if (!isRented) {
            isRented = true;
            System.out.println(model + " kiralandı.");
        } else {
            System.out.println(model + " zaten kiralanmış.");
        }
    }

    public void returnVehicle() {
        if (isRented) {
            isRented = false;
            System.out.println(model + " iade edildi.");
        } else {
            System.out.println("Araç zaten kiralanmamış.");
        }
    }


    public abstract double calculateRentalFee(int days);
    public abstract String getDetails();
}
