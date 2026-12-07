/*
Massiv hoiab väärtusi kindlas järjekorras.
Iga elemendi juurde pääseb indeksi kaudu.
Indeksid algavad nullist.
Massiv on kasulik kui tahad töödelda väärtuste kogumit ühe tsükli abil.
Java-s on massivid tüübi kindlad (type-safe). Näiteks int[] hoiab ainult int-tüüpi väärtusi.
*/
public class Arrays {
    public static void main(String[] args) {

        /*
        int[] on täisarvude massiiv. Deklaratsioon init[] shackEarned näärab massivi tüübi ja nime.
        */
       int[] shackEarned = {4, 7, 10};
       shackEarned[0] = 5; //omistame massiivi esimesele elemendile uue väärtuse
       System.out.println("Numbers on dogs: " + shackEarned.length );

       for (int i = 0; i < shackEarned.length; i++) {
           System.out.println("Dog " + (i + 1) + " earned " + shackEarned[i] + " shacks.");
       }

       //laiendatud for-tsukkel (enhanced for loop) on mugav massiivi elementide läbikäimiseks.
       int total = 0;
       for (int count : shackEarned) {
           total += count; 
       }
       System.out.println("Total shacks earned: " + total);

       //kordamine
       /*
       loo massiiv arvudega 1, 3, 2, 4. Kasuta laiendatud for-tsüklit, et väljastada iga elemendi väärtus ja summa.
       */
         int[] numbers = {1, 3, 2, 4};
         int sum = 0;
         for (int n : numbers) {
             System.out.println("Number: " + n);
             sum += n;
         }
         System.out.println("Sum: " + sum);
         total = 0;
         for (int i = 0; i < numbers.length; i++) {
             total += numbers[i];
         }
         System.out.println("Total: " + total);
    }
}
      
