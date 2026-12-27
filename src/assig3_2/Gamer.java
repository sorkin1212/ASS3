// Dan Ben Baruch - ID: 324179639
// Tal Portal - ID: 212999064

package assig3_2;

public class Gamer extends Thread {

    private int goodFlipsCounter = 0;
    private final GamePlay game;

    public Gamer(GamePlay game) {
        this.game = game;
    }

    public void play() {
        try {
            while (!isInterrupted()
                    && game.getNumOfRounds() < 10) {

                if (game.flipCoin()) {
                    goodFlipsCounter++;
                }

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {
            // Preserve the interruption status.
            Thread.currentThread().interrupt();
        }
    }

    public int getScore() {
        return goodFlipsCounter;
    }

    @Override
    public void run() {
        play();
    }
}