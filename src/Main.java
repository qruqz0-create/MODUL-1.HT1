public class Main {

    static class Vehicle {
        String brand;

        Vehicle(String brand) {
            this.brand = brand;
        }

        void startEngine() {
            System.out.println(brand + " двигатель запущен");
        }
    }

    static class Car extends Vehicle {
        Car(String brand) {
            super(brand);
        }
    }

    static class Motorcycle extends Vehicle {
        Motorcycle(String brand) {
            super(brand);
        }
    }

    public static void main(String[] args) {

        Car car = new Car("Toyota");
        Motorcycle moto = new Motorcycle("Honda");

        car.startEngine();
        moto.startEngine();
    }
}