public class Harjutus3 {
    enum DriveMode {
        ECO,
        SPORT,
        COMFORT
    }

    public static void main(String[] args) {
        DriveMode mode = DriveMode.COMFORT;
        System.out.println("Drive mode: " + mode.name());
        System.out.println("ECO mode? " + (mode == DriveMode.ECO));
        System.out.println("SPORT mode? " + (mode == DriveMode.SPORT));
    }
}
