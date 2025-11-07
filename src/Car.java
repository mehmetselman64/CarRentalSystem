public class Car extends Vehicle {
    public Car(String model, String plate) {
        super(model, plate);
    }

    @Override
    public double calculateRentalFee(int days) {
        return days * 100;
    }

    @Override
    public String getDetails() {
        return "Binek Araç - Model: " + getModel() + ", Plaka: " + getPlate();
    }
}
