public class Enam {
    //enam-tüüp sobib etteantud väärtuste jaoks
    enum Petkind {
        DOG, CAT, BIRD, FISH,RABBIT
    }

    public static void main(String[] args) {
        //Petkind on enum-tüüp, mis sisaldab etteantud väärtusi
        //See on kasulik, kui meil on etteantud väärtused, mida me ei taha muuta
        Petkind myPet = Petkind.DOG;
        //name() tagastab väätuse stringiks
        System.out.println("My pet is a " + myPet.name());

        System.out.println("Is my pet a cat? " + (myPet == Petkind.CAT));
        myPet = Petkind.CAT;
        System.out.println("Is my pet a cat? " + (myPet == Petkind.CAT));
    }
}
