/*
Pärimine (Inheritance) võimaldab luua olemasoleva klassi põhjal alamklassi,
mis pärib selle omandused ja meetodid.
See sobib, kui alamklassi isend on ühtlasi üleklassi (parent või superklassi) isend.
*/
public class Inheritance {
    //See on ülemklass (superclass või parent class)
    static class Dog {
        private final String name;

        Dog(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void rest() {
            System.out.println(name + " is resting.");
        }
    }

    //See on alamklassi (subclass või child class) , mis pärib ülemlassist Dog
    static class Corgi extends Dog {
        Corgi(String name) {
            super(name); //kutsume ülemklassi konstruktorit
        }

        public void herdSlippers() {
            System.out.println(getName() + "is herding slippers.");
        }
    }

    /*
    Lisa klassi Dog alamlassi Poodle , Anna nimi ja kutsu välja ülemklassist pärandatud meetod 
    rest ja lisa uus meetod bark, mis prindib välja "Bark! Bark!".
    */
    static class Poodle extends Dog {
        Poodle(String name) {
            super(name);
        }

        public void bark() {
            System.out.println("Bark! Bark!");
        }
    }

    public static void main(String[] args) {
        Corgi pippin = new Corgi("Pippin");
        pippin.rest(); //kutsume ülemklassist pärandatud meetodit
        pippin.herdSlippers(); //kutsume alamklassist pärandatud meetodit

        Poodle coco = new Poodle("Coco");
        coco.rest();
        coco.bark();
    }
    
}
