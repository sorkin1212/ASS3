// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package assig3_3;

public class SlicerMachine {

    private int numOfCucumbers = 0;
    private int numOfTomatoes = 0;
    private int numOfOnions = 0;
    private int numOfPreparedSalads = 0;

    private final int cucumbersNeededForOneSalad = 5;
    private final int tomatoesNeededForOneSalad = 3;
    private final int onionsNeededForOneSalad = 1;

    private final int numOfSaladsToPrepare;

    public SlicerMachine(int numOfSaladsToPrepare) {
        this.numOfSaladsToPrepare = numOfSaladsToPrepare;
    }

    public synchronized boolean isFinished() {
        return numOfPreparedSalads >= numOfSaladsToPrepare;
    }

    // Wait when the cucumber compartment is full.
    public synchronized void addOneCucumber()
            throws InterruptedException {

        while (!isFinished() &&
               numOfCucumbers >= cucumbersNeededForOneSalad) {
            wait();
        }

        if (isFinished()) {
            return;
        }

        System.out.println("adding one cucumber to the machine");
        numOfCucumbers++;

        notifyAll();
    }

    // Wait when the onion compartment is full.
    public synchronized void addOneOnion()
            throws InterruptedException {

        while (!isFinished() &&
               numOfOnions >= onionsNeededForOneSalad) {
            wait();
        }

        if (isFinished()) {
            return;
        }

        System.out.println("adding one onion to the machine");
        numOfOnions++;

        notifyAll();
    }

    // Wait when the tomato compartment is full.
    public synchronized void addOneTomato()
            throws InterruptedException {

        while (!isFinished() &&
               numOfTomatoes >= tomatoesNeededForOneSalad) {
            wait();
        }

        if (isFinished()) {
            return;
        }

        System.out.println("adding one tomato to the machine");
        numOfTomatoes++;

        notifyAll();
    }

    // Prepare a salad only when all ingredients are available.
    public synchronized void sliceVegetables()
            throws InterruptedException {

        while (!isFinished() &&
               (numOfOnions < onionsNeededForOneSalad ||
                numOfCucumbers < cucumbersNeededForOneSalad ||
                numOfTomatoes < tomatoesNeededForOneSalad)) {

            wait();
        }

        if (isFinished()) {
            return;
        }

        makeNewSalad();

        // Wake up the feeders after freeing space.
        notifyAll();
    }

    private void makeNewSalad() {

        System.out.println("== preparing one more salad ==");

        numOfPreparedSalads++;

        numOfTomatoes -= tomatoesNeededForOneSalad;
        numOfCucumbers -= cucumbersNeededForOneSalad;
        numOfOnions -= onionsNeededForOneSalad;
    }

    public synchronized int getNumOfPreparedSalads() {
        return numOfPreparedSalads;
    }
}