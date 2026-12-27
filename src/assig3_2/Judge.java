// Dan Ben Baruch - ID: 324179639
// Tal Portal - ID: 212999064

package assig3_2;

public class Judge extends Thread {

    private final GamePlay game;

    public Judge(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {

                // Block access to the coin for one second.
                game.makeCoinAvail(false);
                Thread.sleep(1000);

                // Allow players to flip the coin.
                game.makeCoinAvail(true);
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}