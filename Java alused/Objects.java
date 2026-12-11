/* 
Klassid , objektid, väljad, meetodid, konstruktorid.
Klass kirjeldab objektide tüüpi, mis sisaldab välju (andmed) ja meetodeid (funktsionaalsust).
Object on klassi konkreetne isend (instance), mis sisaldab konkreetseid väärtusi.
Konstruktor on eriline meetod, mida kasutatakse objekti loomiseks ja initsialiseerimiseks.

Javas luuakse klassi isend objektid, kasutades new operaatorit

*/

public class Objects {

    static class Cat {
        final String name;
        int shacks;

        // Konstruktor määrab objekti algoleku initial state. Javas on selle mini sama
        //mis klassi nimi ja see ei oma tagastustüüpi.
        Cat(String name, int shacks) {
            this.name = name;
            this.shacks = shacks;
        }

        //void tähendab , et meetod ei tagasta mingit väärtust.
        void eatSnack() {
            if (shacks > 0) {
                shacks--;
            }
        }

        String report() {
            return "Snacks left for " + name + ": " + shacks;
        }
        //lisa klassi Cat meetod greet , mis tagastab tervituse koos kassi nimega.
        //kutsu see välja nii kassi 1, kui kassi 2 puhul ja väljasta mõlemad tervitused.
        String greet() {
            return "Hello, " + name + "!";
        }
    }

    public static void main(String[] args) {
        Cat miso = new Cat("Miso", 3);
        Cat sushi = new Cat("Sushi", 5);
        miso.eatSnack();
        sushi.eatSnack();
        sushi.eatSnack();
        System.out.println(miso.greet());
        System.out.println(sushi.greet());
        System.out.println(miso.report());
        System.out.println(sushi.report());
    }
}

