import java.math.BigDecimal;
import java.math.BigInteger;

public class Variables {
    public static void main(String[] args) {
        //deklareerime muutuja
        int snackCount; //int - täisarvuline muutuja 
        //omistame muutuja väärtuse
        snackCount = 5;
        int snackCount2 = 10; //deklareerimine ja omistame väärtuse ühes reas
            System.out.println("Second snack count: " + snackCount2);
        //snackCount = "15";//viga
        int puppies = 2;
        System.out.println("Puppies: " + puppies + ", available snacks: " + snackCount);

        //byte on 8-bitine täisarvutüüp, mis võib võtta väärtusi vahemikus -128 kuni 127
        byte puppyAgeMonths = 4; //byte - täisarvuline muutuja, mis võtab 1 balti mälu
        System.out.println("Puppy age in months: " + puppyAgeMonths);

        //short on 16-bitine täisarvutüüp, mis võib võtta väärtusi vahemikus -32,768 kuni 32,767
        short footstepsOnWalk = 2_400;
        System.out.println("Foot steps on walk: "  + footstepsOnWalk);

        //long on 64-bitine täisarvutüüp
        long puppyVideoViews = 3_000_000_000L; //L - tähistab long tüüpi
        System.out.println("Puppy videos views: " + puppyVideoViews);

        //float on 32/bitine ujukomaarvutüüp
        float roomTemperature = 22.5f; //float - , f - tähistab float tüüpi
        System.out.println("Room temperature> "  + roomTemperature + "C");

        //double on 64-bitine ujukomaarvutüüp
        double puppyWeightkg = 3.5D; // double - , d - tähistab double tüüpi
        System.out.println("Puppy weight: " + puppyWeightkg + "kg");

        //boolean on tõeväärtus, mis võib olla true või false
        boolean feedingTime = true;
        //feedingTime = "yes" ; //viga, sest boolean võib olla ainult true või false
        System.out.println(" Is it Feeding time? " + feedingTime);

        //char on 16-bitine täisarvutüüp, mis esindab ühte unicode'i märki
        char room = 'A'; // char - 'A' - tähistab ühte Unicode'i märki
        System.out.println("Feeding room: " + room);

        //String on objekt, mis esindab järjestikust märke
        String keeper = "John";
        System.out.println("Keeper: " + keeper + ", feeding room: " + room);

        final int MINUTER_PER_HOUR = 60; // final - muutuja väärtus ei saa muutuda
        System.out.println("Minutes per hour: " + MINUTER_PER_HOUR);
        //MINUTER_PER_HOUR = 61; //viga, sest final muutuja väärtus ei saa muutuda

        System.out.println("Whole snacks per puppy: " + (snackCount / puppies));
        System.out.println("Shacks left after feeding: " + (snackCount % puppies));
        System.out.println("Whole snacks per puppy: " + (double)snackCount / puppies);

        // Integer - on wrapper klass, mis võimaldab kasutada int tüüpi objektina
        // valueOf - tagastab Integer objekti, mis esindab antud int väärtust
        Integer backupSnackCount = Integer.valueOf(12);
        System.out.println("Backup snack count: " + backupSnackCount);

        // Long - on wrapper klass, mis võimaldab kasutada long tüüpi objektina
        Long boxedViews = Long.valueOf(puppyVideoViews);
        System.out.println("Puppy video views (boxed): " + boxedViews);

        // Double - on wrapper klass, mis võimaldab kasutada double tüüpi objektina
        Double boxedWeight = Double.valueOf(puppyWeightkg);
        System.out.println("Puppy weight (boxed): " + boxedWeight + "kg");

        // BigInteger - on klass, mis v]imaldab kasutada suurt täisarvu
        BigInteger virtualPuppyPoints = new BigInteger("9223372036854775808");
        BigInteger updatedvirtualPuppyPoints = virtualPuppyPoints.add(BigInteger.ONE);
        System.out.println("Virtual puppy points: " + updatedvirtualPuppyPoints);

        BigDecimal biscuitPrice = new BigDecimal("0.10");
        BigDecimal ribbonPrice = new BigDecimal("0.20");
        BigDecimal totalPrice = biscuitPrice.add(ribbonPrice);
        System.out.println("Total price in BigDecimal: " + totalPrice);
        System.out.println("Total price in double: " + (0.10 + 0.20));

        String kool = "Ida-Virumaa Kutsehariduskeskus";
        int vanusKuudes = 12;
        System.out.println("Kool: " + kool);
        System.out.println("Vanus kuudes: " + vanusKuudes);

        int maius = 11;
        int kutsikad = 3;
        int jagatis = maius / kutsikad;
        int jaak = maius % kutsikad;
        System.out.println("Jagatis: " + jagatis);
        System.out.println("Jääk: " + jaak);
        System.out.println("Keskmine: " + ((double) maius / kutsikad));
    }
}
