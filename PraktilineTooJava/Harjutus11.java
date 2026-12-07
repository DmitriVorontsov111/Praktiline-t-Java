public class Harjutus11 {
    static class Car {
        private final String name;

        Car(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void startLap() {
            System.out.println(name + " starts a lap.");
        }
    }

    static class SafetyCar extends Car {
        SafetyCar(String name) {
            super(name);
        }

        public void turnOnBeacon() {
            System.out.println(getName() + " switches on the warning beacon!");
        }
    }

    public static void main(String[] args) {
        Car roadCar = new Car("Blue Coupe");
        SafetyCar safetyCar = new SafetyCar("Safety Car");
        roadCar.startLap();
        safetyCar.startLap();
        safetyCar.turnOnBeacon();
    }
}
