// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package assig3_3;

public class CucumbersThread extends Thread {

    private final SlicerMachine machine;

    public CucumbersThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {

        try {
            while (!isInterrupted() && !machine.isFinished()) {
                machine.addOneCucumber();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}