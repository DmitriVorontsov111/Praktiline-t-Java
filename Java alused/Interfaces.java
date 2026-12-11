/*
klass kirjeldab objekti andmeid (väljad) ja meetodeid (funktsioone)
Liides (interface) määrab lepingu, mis kirjeldab, milliseid meetodeid klass
peab rakendama (implementing).
*/

public class Interfaces {
    interface TrickPerformer {
        void performtrick();
    }

    interface Fetcher {
        void fetch();
    }

    // Implements näitab, et klass rakendab liidest (interface).
    static class Dog implements TrickPerformer, Fetcher {
        @Override
        public void performtrick() {
            System.out.println("Dog performs a trick!");
        }

        @Override
        public void fetch() {
            System.out.println("Dog fetches the ball");
        }
    }

    static class Cat implements TrickPerformer {
        @Override
        public void performtrick() {
            System.out.println("Cat performs a trick!");
     
     
        }
    }
    static void showTrick(TrickPerformer performer) {
        performer.performtrick();
    }
    public static void main(String[] args) {
        Dog dog = new Dog();
        showTrick(dog);
        showTrick(new Cat());
        dog.fetch();
    }

}
