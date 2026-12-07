public class Harjutus13 {
    abstract static class Vehicle {
        private final String name;

        Vehicle(String name) {
            this.name = name;
        }

        abstract String inspect();

        void prepare() {
            System.out.println("Testing " + name + ": " + inspect());
            System.out.println(name + " receives an inspection sticker.");
            System.out.println(name + " is ready to drive.");
        }
    }

    static class RallyCar extends Vehicle {
        RallyCar() {
            super("Rally car");
        }

        @Override
        String inspect() {
            return "the mud guards are secure";
        }
    }

    static class ElectricCar extends Vehicle {
        ElectricCar() {
            super("Electric car");
        }

        @Override
        String inspect() {
            return "the battery is charged";
        }
    }

    static class Van extends Vehicle {
        Van() {
            super("Van");
        }

        @Override
        String inspect() {
            return "the cargo area is secure";
        }
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {new RallyCar(), new ElectricCar(), new Van()};
        for (Vehicle vehicle : vehicles) {
            vehicle.prepare();
        }
    }
}
