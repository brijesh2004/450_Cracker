import java.util.ArrayList;
import java.util.List;

public class Queue_Using_Array {
    List<Integer> list = new ArrayList<>();
    int size = 0;
    int start = 0;
    public myQueue(int n) {
        // Define Data Structures
        size = n;
    }

    public boolean isEmpty() {
        // Check if queue is empty
        if(list.size()==start) return true;
        return false;
    }

    public boolean isFull() {
        // Check if queue is full
        if(list.size()-start==size) return true;
        return false;
    }

    public void enqueue(int x) {
        list.add(x);
    }

    public void dequeue() {
        // Dequeue
    if(start==list.size()) return;
      start++;
    }

    public int getFront() {
        // Get front element
        if(start==list.size()) return -1;
        return list.get(start);
    }

    public int getRear() {
        // Get last element
        if(start==list.size()) return -1;
        return list.get(list.size()-1);
    }
}
