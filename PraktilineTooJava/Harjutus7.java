import java.util.Scanner;

public class Harjutus7 {
    public static void main(String[] args) {
        String[] parts = {"a spark plug", "a spare mirror", "a headlight bulb", "a tire"};
        Scanner input = new Scanner(System.in);

        System.out.println("Choose a parts box from 1 to " + parts.length + ":");
        if (!input.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            input.close();
            return;
        }

        int boxNumber = input.nextInt();
        input.close();
        if (boxNumber < 1 || boxNumber > parts.length) {
            System.out.println("That box does not exist.");
            return;
        }

        System.out.println("You found " + parts[boxNumber - 1] + "!");
        int closedBoxes = parts.length - 1;
        System.out.println("Closed boxes: " + closedBoxes);
    }
}
