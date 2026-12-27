// Dan Ben Baruch - ID: 324179639
// Tal Portal - ID: 212999064

package assig3_2;

import java.util.Random;

public class GamePlay {

    private boolean coin_available = false;
    private int rounds_counter = 0;
    private final Random random = new Random();

    public synchronized void makeCoinAvail(boolean val) {
        coin_available = val;

        if (val) {
            notifyAll();
        }
    }

    public synchronized boolean flipCoin()
            throws InterruptedException {

        // Wait until the coin becomes available.
        while (!coin_available && rounds_counter < 10) {
            System.out.println(
                Thread.currentThread().getName()
                + " is waiting for coin"
            );

            wait();
        }

        // Prevent additional flips after the game ends.
        if (rounds_counter >= 10) {
            return false;
        }

        System.out.println(
            Thread.currentThread().getName()
            + " is flipping coin"
        );

        coin_available = false;
        rounds_counter++;

        boolean result = random.nextInt(2) == 1;

        makeCoinAvail(true);

        return result;
    }

    public synchronized int getNumOfRounds() {
        return rounds_counter;
    }
}