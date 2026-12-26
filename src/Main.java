public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver d1 = new Driver("Bekarys", "KZ-102938");
        Driver d2 = new Driver("Dias", "KZ-556677");
        car.setDriver(d1);
        bike.setDriver(d1);
        truck.setDriver(d2);
        Vehicle[] vehicles = { car, bike, truck };

        for (Vehicle v : vehicles) {
            System.out.println("--------------------------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("Driver: Not assigned");
            }
        }
    }
}