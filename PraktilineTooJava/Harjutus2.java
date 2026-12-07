public class Harjutus2 {
    public static void main(String[] args) {
        String carModel = "Blue Hatchback";
        int gates = 3;
        final int POINTS_PER_GATE = 2;
        int cleanFinishBonus = 3;
        boolean pitStop = true;

        int score = gates * POINTS_PER_GATE + cleanFinishBonus;
        System.out.println(carModel + " passed " + gates + " gates.");
        System.out.println("Slalom score: " + score);
        System.out.println("Pit stop: " + pitStop);
    }
}
