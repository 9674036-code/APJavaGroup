package LinkedListProject;
import java.util.LinkedList;

public class StackQueue<T> { // T is set as the tpye of the Deque: this is actually the syntax controling instantiation like ArrayList<type>
    
    private LinkedList<T> list = new LinkedList<T>(); // Generic type linked list
    private int tog; // Toggle between use as a stack, queue, or deque
    
    public Deque(int tog) { // user sets queue, stack, or deque
        this.tog = tog; // 0 = stack, 1 = queue, 2 = deque
    }
    
    public void push(T element) {
        list.add(element);
    }

    public T pop() {
        if(tog == 0 || tog == 2) {
            returnVal =list.remove(0);
            return returnVal;
        } else {
            throw new NoSuchMethodError("Pop method only applies for stack or deque.");
        }
    }

    public T pop() {
        if(tog == 0 || tog == 2) {
            list.remove(0);
            return list.get(0);
        } else {
            throw new NoSuchMethodError("Pop method only applies for stack or deque.");
        }
    }

    public T peek() {
        return list.get(0);
    }

}
