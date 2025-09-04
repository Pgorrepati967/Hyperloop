import java.util.NoSuchElementException;

public class LoopStation {
  protected Track waitingFirst;
  protected Track waitingEconomy;
  protected Track launched;

  public LoopStation() {
    waitingFirst = new Track();
    waitingEconomy = new Track();
    launched = new Track();
  }

  public Pod createPod(int capacity, boolean isFirstClass) {
    int podClass = isFirstClass ? Pod.FIRST : Pod.ECONOMY;
    Pod pod = new Pod(capacity, podClass);
    pod.isFunctional();
    if (podClass == Pod.FIRST) {
      waitingFirst.add(pod);
    } else {
      waitingEconomy.add(pod);
    }
    return pod;
  }

  public void launchPod() throws NoSuchElementException {
    if (waitingFirst.isEmpty() && waitingEconomy.isEmpty()) {
      throw new NoSuchElementException();
    }
    LinkedNode current = waitingEconomy.head;
    for (int i = 0; i < waitingEconomy.size(); i++) {
      launched.add(current.getPod());
      waitingEconomy.remove(i);
      i--;
      current = current.getNext();
    }
    current = waitingFirst.tail;
    for (int i = waitingFirst.size() - 1; i >= 0; i--) {
      launched.add(current.getPod());
      waitingFirst.remove(i);
      i++;
      current = current.getPrev();
    }
  }

  public int clearMalfunctioning() {
    int total = 0;
    LinkedNode current = launched.head;
    int index = 0;
    while (current != null) {
      try {
        current.getPod().getPodClass();
      } catch (MalfunctioningPodException e) {
        total++;
        launched.remove(index);
        current = launched.head;
        index = 0;
        continue;
      }
      current = current.getNext();
      index++;
    }
    return total;
  }

  public int getNumWaiting() {
    return waitingFirst.size() + waitingEconomy.size();
  }

  public int getNumLaunched() {
    return launched.size();
  }

  public int getNumPassengers() {
    int total = 0;
    LinkedNode current = waitingFirst.head;
    while (current != null) {
      try {
        total += current.getPod().getCapacity();
      } catch (MalfunctioningPodException e) {
      }
      current = current.getNext();
    }
    current = waitingEconomy.head;
    while (current != null) {
      try {
        total += current.getPod().getCapacity();
      } catch (MalfunctioningPodException e) {
      }
      current = current.getNext();
    }
    current = launched.head;
    while (current != null) {
      try {
        total += current.getPod().getCapacity();
      } catch (MalfunctioningPodException e) {
      }
      current = current.getNext();
    }

    return total;
  }
}
