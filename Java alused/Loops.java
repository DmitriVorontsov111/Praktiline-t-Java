/*
Tsükkel loop kordab koodiplokki.
Java-s on kolm põhilist tsükli tüüpi: for, while ja do-while ja for.
For sodib, kui sammude arv on teada või kasutatakse loenduri (counter) muutujat.
while kontrollib tingimust enne iga kordamist interation.
Do-while tagab, et koodiplokk täidetakse vähemalt ühe korra.
*/

public class Loops {
    public static void main(String[] args) {
        /*
        for-tsüklis täidetakse derlaratsioon int lap = 1; ainult kord, enne kui tsükkel algab.
        */
        for (int lap = 1; lap <= 5; lap++) {
            System.out.println("puppy obstacle cource, lap " + lap);
        }

        /*
        continue jätab vahele tsükli praeguse kordamise (iteration) ja läheb järgmise kordamise juurde.
        break katkestab tsükli täielikult.
        */

        for (int backet = 1; backet <=6; backet++) {
            if (backet == 3) {
                continue; // jätab vahele 3.korvi
            }
            if (backet == 5) {
                break; // katkestab tsükli 5. korvi juures
            }
            System.out.println("Checked dog toy basket " + backet);
        }

        int shacksLeft = 2;
        while (shacksLeft > 0) {
            System.out.println("Puppy shack time! shacks left: " + shacksLeft);
            shacksLeft--; //sama kui shacksLeft = shacksLeft - 1;
        }

        /*
        do-while tagab, et koodiplokk täidetakse vähemalt ühe korra.
        */
        int minimumchecks = 0;
        int checksDone = 0;
        do {
            System.out.println("Checking the puppy club card");
            checksDone++;
        } while (checksDone < minimumchecks);

        //kordamine for-tsükkel, mis väljastab kursika nelja hüppe numbrid ühest neljani.
        //lisa continue , mis jätab vahele hüppe numbriga kaks.
        for (int jump = 1; jump <= 4; jump++) {
            if (jump == 2) {
                continue; // jätab vahele hüppe numbriga kaks
            }
            System.out.println("Jump number: " + jump);
        }
    }
}
