/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: tester Code to check LoopStation is working properly)
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com and javapoint.com to check to find certain methods and understand
/////////////////////////////// what some methods did
//
//
///////////////////////////////////////////////////////////////////////////////
import java.util.NoSuchElementException;

/**
 * This class tests the LoopStation class, and by extension, the Track class
 */
public class LoopStationTester {
  // getStackTrace();

  /**
   * Checks the correctness of the createPod() method. This method should: - create a Pod with the
   * given capacity and podClass - add it to the correct end of the correct Track in the LoopStation
   * - return a reference (shallow copy) to that Pod Note that the tracks in LoopStation are
   * protected, so you may access them directly for testing purposes
   * 
   * @return true if createPod() is functioning correctly, false otherwise
   */
  public static boolean testCreatePod() {
    int capacity = 8;
    boolean isFirstClass = false;
    LoopStation station = new LoopStation();
    Pod pod1 = new Pod(capacity, 1);
    Pod pod2 = station.createPod(capacity, isFirstClass);

    if (!pod1.equals(pod2)) {
      return false;
    }
    if (!station.waitingEconomy.contains(pod2)) {
      return false;
    }
    return true;
  }

  /**
   * Checks the correctness of the launchPod() method. This method should: - throw a
   * NoSuchElementException if no pods are waiting to launch - launch first class pods from the END
   * of the waitingFirst track - launch economy class pods from the BEGINNING of the waitingEconomy
   * track - launch ALL first class pods before launching ANY economy class pods Note that the
   * tracks in LoopStation are protected, so you may access them directly for testing purposes
   * 
   * @return true if launchPod() is functioning correctly, false otherwise
   */
  public static boolean testLaunchPod() {
    LoopStation station = new LoopStation();
    try {
        station.launchPod();
        return false;  
    } catch (NoSuchElementException e) {
    }
    station.createPod(2, false); 
    station.createPod(1, false);
    station.waitingEconomy.addPassenger("Josh2", false);
    station.waitingEconomy.addPassenger("PJ2", false);
    station.createPod(2, true); 
    station.waitingFirst.addPassenger("Alice1", true);
    station.waitingFirst.addPassenger("Bob1", true);
    String expectedLaunchOrder = "";
    LinkedNode current = station.waitingFirst.tail;
    while (current != null) {
        try {
            if (current.getPod().getPodClass() == Pod.FIRST) { 
                expectedLaunchOrder += current.getPod().toString() + "\n";
            }
        } catch (MalfunctioningPodException e) {
        }
        current = current.getPrev();
    }
    current = station.waitingEconomy.head;
    while (current != null) {
        try {
            if (current.getPod().getPodClass() == Pod.ECONOMY) { 
                expectedLaunchOrder += current.getPod().toString() + "\n";
            }
        } catch (MalfunctioningPodException e) {
        }
        current = current.getNext();
    }
    station.launchPod();
    String actualLaunchOrder = station.launched.toString();
    if (!expectedLaunchOrder.equals(actualLaunchOrder)) {
        return false;
    }
    return true;
}
  /**
   * Checks the correctness of the clearMalfunctioning() method. This method should: - repeatedly
   * check the launched track for malfunctioning pods - remove those pods correctly - report the
   * number of pods it removed once there are no longer any malfunctioning pods
   * 
   * Things to consider when you are testing:
   * 
   * - there is a protected setNonFunctional() method you may use for testing purposes to ensure
   * that at least one pod is non-functional
   * 
   * - calling isFunctional() on a Pod may cause it to malfunction! You should come up with an
   * alternate way to check whether a Pod is functional, if you have not already.
   * 
   * - verify that the difference in number of pods from before the method was called and after the
   * method was called is equal to the number that it reported
   * 
   * @return true if clearMalfunctioning() is functioning correctly, false otherwise
   */
  public static boolean testClearMalfunctioning() {
    LoopStation station = new LoopStation();
    station.createPod(1, false);
    station.createPod(1, false);
    station.createPod(1, false);
    station.createPod(1, false);
    station.waitingEconomy.head.getPod().setNonFunctional();
    station.waitingEconomy.head.getNext().getPod().setNonFunctional();
    station.launchPod();
    int pod = station.launched.size();
    int clear = station.clearMalfunctioning();
    int newPod = station.launched.size();
    if (newPod != pod - clear) {
      return false;
    }
    return true;
  }

  /**
   * Checks the correctness of the three getNumXXX() methods from LoopStation. This will require
   * adding Pods of various types, loading them with passengers, and launching them.
   * 
   * @return true if the getNumXXX() methods are all functioning correctly, false otherwise
   */
  public static boolean testGetNums() {
    LoopStation station = new LoopStation();
    station.createPod(1, false);
    station.createPod(1, false);
    if (station.getNumWaiting() != 2) {
      return false;
    }
    station.waitingEconomy.addPassenger("Josh", false);
    station.waitingEconomy.addPassenger("PJ", false);
    station.launchPod();
    if (station.getNumLaunched() != 2) {
      return false;
    }
    if (station.getNumPassengers() != 2) {
      return false;
    }
    return true;
  }

  public static void main(String[] args) {
    boolean test1 = testCreatePod();
    System.out.println("testCreatePod: " + (test1 ? "PASS" : "fail"));

    boolean test2 = testLaunchPod();
    System.out.println("testLaunchPod: " + (test2 ? "PASS" : "fail"));

    boolean test3 = testClearMalfunctioning();
    System.out.println("testClearMalfunctioning: " + (test3 ? "PASS" : "fail"));

    boolean test4 = testGetNums();
    System.out.println("testGetNums: " + (test4 ? "PASS" : "fail"));

    System.out.println("ALL TESTS: " + ((test1 && test2 && test3 && test4) ? "PASS" : "fail"));
  }

}
