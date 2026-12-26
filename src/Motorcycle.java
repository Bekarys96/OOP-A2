public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);

        this.hasSidecar = hasSidecar;
    }
    public void startEngine() {
        System.out.println(brand + " motorcycle engine started.");
    }
    public void stopEngine() {
        System.out.println(brand + " motorcycle engine stopped.");
    }
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle | Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}
