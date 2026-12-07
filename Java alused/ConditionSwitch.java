/*
switch võimaldab valida ühe väärtuse põhjal sobiva koodiharu.
see on kasulik, kui on mitu võimalikku väärtust ja igaühe jaoks on erinev tegevus.
*/
public class ConditionSwitch {
    public static void main(String[] args) {
        String command = "sit";

        /*
        klassikaline switch sobib näiteks int-, char- ja String-tüüpi väärtuste jaoks.
        */
        switch (command) {
            case "sit":
                System.out.println("Sit, please.");
                break;
            case "fetch":
                System.out.println("Fetch the ball.");
                break;
            default:
                System.out.println("Unknown command.");
        }

        int roomnumber = 2;
        switch (roomnumber) {
            case 1:  
            case 2:
                System.out.println("kitchen room.");
                break;
            case 3:
                System.out.println("living room.");
                break;
            default:
                System.out.println("Unknown room");
        }
        //Java 14+
        String message = switch (command) {
            case "sit" -> "Sit, please.";
            case "fetch" -> "Fetch the ball.";
            default -> "Unknown command.";
        };
        System.out.println(message);

     


        /*
        Loo string-tüüpi muutuja "activity". Kirjuta switch-lause harudega "eat", "play" ja "sleep".
        Iga haru väljastab sobiva tegevuse sõnumi. Lisa ka default-haru, mis väljastab "Unknown activity".
        */
       String activity = "Eat";
       switch (activity) {
            case "eat":
                System.out.println("Time to eat!");
                break;
            case "play":
                System.out.println("Let's play!");
                break;
            case "sleep":
                System.out.println("Time to sleep!");
                break;
            default:
                System.out.println("Unknown activity.");
        }
    }
}
       
