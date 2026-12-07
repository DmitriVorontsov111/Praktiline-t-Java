public class Harjutus12 {
    static class Car {
        public String serviceAction() {
            return "gets a quick inspection";
        }
    }

    static class RallyCar extends Car {
        @Override
        public String serviceAction() {
            return "gets mud washed off its windshield";
        }
    }

    static class RaceCar extends Car {
        @Override
        public String serviceAction() {
            return "gets fresh tires";
        }
    }

    static class ElectricCar extends Car {
        @Override
        public String serviceAction() {
            return "gets its battery checked";
        }
    }

    public static void main(String[] args) {
        Car[] cars = {new RallyCar(), new RaceCar(), new ElectricCar()};
        int carNumber = 1;
        for (Car car : cars) {
            System.out.println("Car " + carNumber + ": This car " + car.serviceAction() + "!");
            carNumber++;
        }
    }
}
