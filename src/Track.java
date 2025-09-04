public class Track implements ListADT<Pod> {
  protected LinkedNode head;
  protected LinkedNode tail;
  private int size = 0;

  public boolean addPassenger(String name, boolean isFirstClass) {
    if (size == 0) {
      return false;
    }
    int passengerClass;
    if (isFirstClass) {
      passengerClass = Pod.FIRST;
    } else {
      passengerClass = Pod.ECONOMY;
    }
    LinkedNode current = head;
    while (current != null) {
      try {
        if (!current.getPod().isFull() && current.getPod().getPodClass() == passengerClass) {
          current.getPod().addPassenger(name);
          return true;
        }
      } catch (MalfunctioningPodException e) {
        System.err.println("Pod malfunction: " + e.getMessage());
      }
      current = current.getNext();
    }
    return false;
  }

  public int findPassenger(String name) {
    if (size == 0)
      return -1;
    int index = 0;
    LinkedNode current = head;
    while (current != null) {
      try {
        if (current.getPod().containsPassenger(name)) {
          return index;
        }
      } catch (MalfunctioningPodException e) {
        System.err.println("Pod malfunction: " + e.getMessage());
      }
      current = current.getNext();
      index++;
    }
    return -1;
  }

  public int findFirstNonFunctional() {
    if (size == 0)
      return -1;
    LinkedNode current = head;
    for (int i = 0; current != null; current = current.getNext(), i++) {
      try {
        current.getPod().getPodClass();
      } catch (MalfunctioningPodException e) {
        return i;
      }
    }
    return -1;
  }

  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public void clear() {
    head = null;
    tail = null;
    size = 0;
  }

  @Override
  public void add(Pod newElement) {
    LinkedNode newNode = new LinkedNode(newElement);
    try {
      if (head == null) {
        head = newNode;
        tail = newNode;
      } else {
        if (newElement.getPodClass() == 0) {
          newNode.setNext(head);
          head.setPrev(newNode);
          head = newNode;
        } else {
          tail.setNext(newNode);
          newNode.setPrev(tail);
          tail = newNode;
        }
      }
      size++;
    } catch (MalfunctioningPodException e) {
    }
  }

  @Override
  public Pod get(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException();
    }
    LinkedNode current = head;
    for (int i = 0; i < index; i++) {
      current = current.getNext();
    }
    return current.getPod();
  }

  @Override
  public boolean contains(Pod toFind) {
    LinkedNode current = head;
    while (current != null) {
      if (current.getPod().equals(toFind)) {
        return true;
      }
      current = current.getNext();
    }
    return false;
  }

  @Override
  public Pod remove(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Index out of bounds: " + index);
    }
    LinkedNode removedNode;
    if (index == 0) {
      removedNode = head;
      head = head.getNext();
      if (head != null) {
        head.setPrev(null);
      } else {
        tail = null;
      }
    } else if (index == size - 1) {
      removedNode = tail;
      tail = tail.getPrev();
      if (tail != null) {
        tail.setNext(null);
      } else {
        head = null;
      }
    } else {
      LinkedNode current = head;
      for (int i = 0; i < index; i++) {
        current = current.getNext();
      }
      removedNode = current;
      LinkedNode nextNode = current.getNext();
      LinkedNode prevNode = current.getPrev();
      if (nextNode != null)
        nextNode.setPrev(prevNode);
      if (prevNode != null)
        prevNode.setNext(nextNode);
    }
    size--;
    return removedNode.getPod();
  }

  @Override
  public String toString() {
    String passengers = "";
    LinkedNode current = head;
    for (int i = 0; i < this.size(); i++) {
      passengers += current.getPod().toString() + "\n";
      current = current.getNext();
    }
    return passengers;
  }
}
