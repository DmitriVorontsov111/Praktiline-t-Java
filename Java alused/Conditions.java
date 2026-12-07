public class Conditions {
    public static void main(String[] args) {
        int age = 11;
        boolean hasTicket = true;
        boolean withAdult = false;

        if (!hasTicket) {
            System.out.println("Pick up a ticket at the entrance.");
        } else if (age < 12) {
            System.out.println("You can enter the show.");
        } else {
                if (withAdult) {
                    System.out.println("You can enter the show with an adult.");
                } else {
                    System.out.println("You need to be accompanied by an adult.");
           }
        }
        String animal = "Cat";
        boolean hasAccess = hasTicket && (age >= 12 || withAdult);
        if (hasAccess && "Cat".equals(animal)) {
            System.out.println("show starts in 5 minutes.");
        } 
    }
}



