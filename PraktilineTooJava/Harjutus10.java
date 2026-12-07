public class Harjutus10 {
    static class ParkingMeter {
        private static final int PRICE = 3;
        private int coins;

        boolean insertCoin(int value) {
            if (value <= 0) {
                return false;
            }
            coins += value;
            return true;
        }

        boolean buyParkingTicket() {
            if (coins < PRICE) {
                return false;
            }
            coins -= PRICE;
            return true;
        }

        int getCoins() {
            return coins;
        }

        int refund() {
            int refundedCoins = coins;
            coins = 0;
            return refundedCoins;
        }
    }

    public static void main(String[] args) {
        ParkingMeter meter = new ParkingMeter();
        meter.insertCoin(1);
        System.out.println("Parking ticket issued? " + meter.buyParkingTicket());
        meter.insertCoin(3);
        System.out.println("Parking ticket issued? " + meter.buyParkingTicket());
        System.out.println("Coins left: " + meter.getCoins());
        System.out.println("Refunded coins: " + meter.refund());
        System.out.println("Coins after refund: " + meter.getCoins());
    }
}
