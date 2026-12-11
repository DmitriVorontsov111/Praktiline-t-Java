import java.util.Scanner;

public class CarDealership {
    static int readNumber(Scanner input) {
        while (!input.hasNextInt()) {
            input.nextLine();
            System.out.println("Sisesta number.");
        }
        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    public static void main(String[] args) {
        Car[] cars = {
            new PetrolCar("Skoda Fabia", 7500),
            new PetrolCar("Mazda 3", 11000),
            new ElectricCar("Nissan Leaf", 17500)  
        };
        int budget = 20000;

        System.out.println("Tere tulemast autosalongi!");
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.printf("\nSinu eelarve: %d eurot%n", budget);
                System.out.println("1. Vaata autosid");
                System.out.println("2. Tee proovisõit");
                System.out.println("3. Osta auto");
                System.out.println("4. Näita eelarvesse mahtuvaid autosid");
                System.out.println("0. Lahku salongist");
                System.out.print("Sinu valik: ");

                   int action = readNumber(input);

                switch (action) {
                    case 0:
                        System.out.println("Aitäh külastamast!");
                        return;

                    case 1:
                        showCars(cars);
                        break;

                    case 2:
                    case 3:
                        showCars(cars);
                        System.out.print("Vali auto number (0 = tagasi): ");

                        int number = readNumber(input);

                        if (number == 0) {
                            break;
                        }

                        if (number < 1 || number > cars.length) {
                            System.out.println("Sellise numbriga autot pole.");
                            break;
                        }

                        Car car = cars[number - 1];

                        if (car.isSold()) {
                            System.out.println("See auto on juba müüdud.");
                        } else if (action == 2) {
                            startTestDrive(car);
                        } else {
                            budget = buyCar(car, budget);
                        }
                        break;

                    case 4:
                        showAffordableCars(cars, budget);
                        break;

                    default:
                        System.out.println(
                            "Sisesta menüüs oleva valiku number.");
                    }
                }
           }
        }

    private static void showCars(Car[] cars) {
        for (int index = 0; index < cars.length; index++) {
            Car car = cars[index];

            String status = car.isSold() ? "müüdud" : "saadaval";

            System.out.printf("%d. %s - %d eurot (%s)%n",
                    index + 1,
                    car.getModel(),
                    car.getPrice(),
                    status);
        }
    }

    // UUS MEETOD ÜLESANDE JAOKS
    private static void showAffordableCars(Car[] cars, int budget) {
        boolean found = false;

        System.out.println("Eelarvesse mahtuvad autod:");

        for (int index = 0; index < cars.length; index++) {
            Car car = cars[index];

            if (!car.isSold() && car.getPrice() <= budget) {
                System.out.printf("%d. %s - %d eurot%n",
                        index + 1,
                        car.getModel(),
                        car.getPrice());

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "Eelarvesse sobivaid autosid ei leitud."
            );
        }
    }

    private static void startTestDrive(TestDrivable vehicle) {
        System.out.println("Proovisõit algab.");
        vehicle.testDrive();
    }

    private static int buyCar(Sellable item, int budget) {
        int price = item.getPrice();

        if (budget < price) {
            System.out.println(
                "Selle auto ostmiseks ei jätku raha."
            );
            return budget;
        }

        item.markSold();

        System.out.println(
            "Ost õnnestus. Maksid " + price + " eurot."
        );

        return budget - price;
    }

    interface TestDrivable {
        void testDrive();
    }

    interface Sellable {
        int getPrice();
        void markSold();
    }

    abstract static class Car implements TestDrivable, Sellable {

        private final String model;
        private final int price;
        private boolean sold;

        Car(String model, int price) {
            this.model = model;
            this.price = price;
        }

        String getModel() {
            return model;
        }

        boolean isSold() {
            return sold;
        }

        @Override
        public int getPrice() {
            return price;
        }

        @Override
        public void markSold() {
            sold = true;
        }
    }

    static class PetrolCar extends Car {

        PetrolCar(String model, int price) {
            super(model, price);
        }

        @Override
        public void testDrive() {
            System.out.println(
                getModel() +
                ": käivitad mootori ja proovid sõidu ajal käike vahetada."
            );
        }
    }

    static class ElectricCar extends Car {

        ElectricCar(String model, int price) {
            super(model, price);
        }

        @Override
        public void testDrive() {
            System.out.println(
                getModel() +
                ": auto kiirendab vaikselt ja näitab aku laetust."
            );
        }
    }
}


               

