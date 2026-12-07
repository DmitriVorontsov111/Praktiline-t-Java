public class Harjutus3 {
    enum DriveMode {
        ECO,
        SPORT,
    }

    public static void main(String[] args) {
        DriveMode mode = DriveMode.ECO;
        System.out.println("Drive mode: " + mode.name());
        System.out.println("ECO mode? " + (mode == DriveMode.ECO));
    }
}
