// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package assig3_3;

public class OnionThread extends Thread {

    private final SlicerMachine machine;

    public OnionThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {

        try {
            while (!isInterrupted() && !machine.isFinished()) {
                machine.addOneOnion();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}