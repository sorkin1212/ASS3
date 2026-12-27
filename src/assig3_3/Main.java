// Dan Ben Baruch - ID: 324179639//
// Tal Portal - ID: 212999064//

package assig3_3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("Please Type How Many Salads To Prepare:");

        Scanner scan = new Scanner(System.in);

        final int numOfSaladsToPrepare = scan.nextInt();

        System.out.println("Preparing " +
                numOfSaladsToPrepare + " Salads...");

        SlicerMachine machine =
                new SlicerMachine(numOfSaladsToPrepare);

        CucumbersThread cucumbers = new CucumbersThread(machine);
        TomatoesThread tomatoes = new TomatoesThread(machine);
        OnionThread onions = new OnionThread(machine);
        SlicerThread slicer = new SlicerThread(machine);

        cucumbers.start();
        tomatoes.start();
        onions.start();
        slicer.start();

        try {
            // Wait until the requested salads are prepared.
            slicer.join();

            // Wait for all vegetable feeders to finish.
            cucumbers.join();
            tomatoes.join();
            onions.join();

        } catch (InterruptedException e) {

            slicer.interrupt();
            cucumbers.interrupt();
            tomatoes.interrupt();
            onions.interrupt();

            Thread.currentThread().interrupt();

            scan.close();
            return;
        }

        System.out.println("Done");

        scan.close();
    }
}
