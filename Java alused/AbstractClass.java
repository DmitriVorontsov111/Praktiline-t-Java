/*
abstract class on klass, mida ei saa otse instantsida (luua selle pähjal objektil).
*/

public class AbstractClass {
    abstract static class Pet {
        private final String name;

        Pet(String name) {
            this.name = name;
        }
        //abstraktne meetod, mida alamklassid peavad ümbersõnastama (overriding)
        public abstract String FavoriteFood();

        public String FeedingPlan() {
            return name + " likes " + FavoriteFood() + " to " + name;
        }
    }
    static class Cat extends Pet {
        Cat(String name) {
            super(name);
        }

        @Override
        public String FavoriteFood() {
            return "Fish";
        }
    }

    static class Dog extends Pet {
        Dog(String name) {
            super(name);
        }

        @Override
        public String FavoriteFood() {
            return "Chicken";
        }
    }

    public static void main(String[] args) {
        Pet[] pets = {new Cat("Whiskers"), new Dog("Buddy")};
        for (Pet pet : pets) {
            System.out.println(pet.FeedingPlan());
        }
    }
}

