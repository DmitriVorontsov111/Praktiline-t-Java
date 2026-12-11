/*
OOP -objektorienteeritud programmeerimine
OOP korraldab programmi objektide ümber.
Iga object on iseseisev ja sisaldab andmeid (muutujaid) ja funktsioone (meetodeid).

*/
public class OOP {

    static class Kitten {
        private final String name;
        //kapseldamine (encapsulation) on OOP põhimõte tähendab,
        // et andmed (väljad) on kaitstud ja neid saab muuta ainult läbi meetodite.
        private  int snackEaten;

        Kitten(String name) {
            this.name = name;
        }

        void eatSnack() {
            snackEaten++;
        }

        String report() {
            return "Snacks eaten by " + name + ": " + snackEaten;
        }
    }

    static class Keeper {
        /*
        Meetod saab argumendiks kassipoja.
        See on objektide koostöö näide, kus üks onject (Keeper) kutsub välja teise objekti (Kitten) meetodi
        */

        void feed(Kitten kitten) {
            kitten.eatSnack();
            System.out.println(kitten.report());
        }
    }

    public static void main(String[] args) {
        Keeper keeper = new Keeper();
        Kitten miso = new Kitten("Miso");
        keeper.feed(miso);
        // loo teine kasspoeg ja sööda teda Keeperi kaudu üks kord.
        //aga misp - kaks korda
        keeper.feed(miso);
        Kitten sushi = new Kitten("Sushi");
        keeper.feed(sushi);
        keeper.feed(sushi);
    }
}
