/*
Kapseldamine (encapsulation) on objektorienteeritud programmerimise põhimõte,
piirab otsest ligipääsu objekti andmetele ja meetoditele.
Väline kood kasutab objekti meetodeid, et pääseda ligi andmetele, mis on kapseldatud private
ja kaitstud.
Javas piirab väljale ligipääsu märksõna private
*/


public class encapsulation {

    static class DogTreatBowl {
        private final int capacity; //kapseldatud (private) väli
        private int snackCount;

        DogTreatBowl(int capacity) {
            if (capacity < 1) {
                throw new IllegalArgumentException("Capacity must be greater than zero.");
            }
            this.capacity = capacity;
        }

        public boolean add(int count) {
            if (count < 1) {
                return false;
            }

            snackCount = Math.min(snackCount + count, capacity);
            return true;
        }

        public int getTreatCount() {
            return snackCount;
        }
        /*
        Lisa lassile DogTreatBowl avalik meetod takeTreats , mille tagatustüüp on boolean.
        See eemaldab ühe maluse ja tagastab true
        Tuhja kausi korral tagastab meetod false
        Kontrolliga kuidas töötab
        */
        public boolean takeTreats() {
            if (snackCount == 0) {
                return false;
            }

            snackCount--;
            return true;
        }

    }
    
    public static void main(String[] args) {
        DogTreatBowl bowl = new DogTreatBowl(5);
        System.out.println("Add 3 dog treats: " + bowl.add(3));
        System.out.println("Add 4 dog treats: " + bowl.add(4));
        System.out.println("Add 4 dog treats: " + bowl.add(-4));
        System.out.println("Current teraet count: " + bowl.getTreatCount());
    }
}
