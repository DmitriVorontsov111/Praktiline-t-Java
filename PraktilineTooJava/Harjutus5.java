public class Harjutus5 {
    public static void main(String[] args) {
        String command = "lights";

        switch (command) {
            case "park":
                System.out.println("The car parks.");
                break;
            case "lights":
            case "headlights":
                System.out.println("The headlights switch on.");
                break;
            case "horn":
                System.out.println("The car honks!");
                break;
            default:
                System.out.println("Unknown car command!");
        }
    }
}
