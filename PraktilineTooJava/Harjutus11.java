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

        public void stop() {
            System.out.println(name + " stops.");
        }
    }

    static class SafetyCar extends Car {
        SafetyCar(String name) {
            super(name);
        }

        public void turnOnBeacon() {
            System.out.println(getName() + " switches on the warning beacon!");
        }

        public void reportTrackClear() {
            System.out.println("The track is clear.");
        }
    }

    public static void main(String[] args) {
        Car roadCar = new Car("Blue Coupe");
        SafetyCar safetyCar = new SafetyCar("Safety Car");

        roadCar.startLap();
        safetyCar.startLap();
        safetyCar.turnOnBeacon();
        safetyCar.reportTrackClear();
        roadCar.stop();
        safetyCar.stop();
    }
}
