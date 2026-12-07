public class Harjutus4 {
    public static void main(String[] args) {
        boolean hasPass = true;
        String accessCode = "4242";

        if (hasPass) {
            if ("4242".equals(accessCode)) {
                System.out.println("The garage gate opens!");
            } else {
                System.out.println("Incorrect garage code.");
            }
        } else {
            System.out.println("The driver needs a pass.");
        }
    }
}
