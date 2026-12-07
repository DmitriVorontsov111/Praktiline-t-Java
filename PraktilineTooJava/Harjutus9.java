public class Harjutus9 {
    static class RallyCar {
        private final String name;
        private int score;

        RallyCar(String name) {
            this.name = name;
        }

        void addPoints(int points) {
            score += points;
        }

        void showScore() {
            System.out.println(name + ": " + score + " points");
        }
    }

    static class Checkpoint {
        private final int points;

        Checkpoint(int points) {
            this.points = points;
        }

        void pass(RallyCar player) {
            player.addPoints(points);
        }
    }

    public static void main(String[] args) {
        RallyCar blueCar = new RallyCar("Blue Coupe");
        RallyCar redCar = new RallyCar("Red Hatchback");
        Checkpoint checkpoint = new Checkpoint(2);
        Checkpoint secondCheckpoint = new Checkpoint(3);

        checkpoint.pass(blueCar);
        secondCheckpoint.pass(blueCar);
        checkpoint.pass(redCar);

        blueCar.showScore();
        redCar.showScore();
    }
}
