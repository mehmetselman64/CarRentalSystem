
public class Motorcycle extends Vehicle {
    public Motorcycle(String model, String plate) {
        super(model, plate);
    }

    @Override
    public double calculateRentalFee(int days) {
        return days * 50;
    }

    @Override
    public String getDetails() {
        return "Motosiklet - Model: " + getModel() + ", Plaka: " + getPlate();
    }
}
