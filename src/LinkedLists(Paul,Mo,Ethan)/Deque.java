package LinkedListProject;
import java.util.LinkedList;

public class StackQueue<T> { // T is set as the tpye of the Deque: this is actually the syntax controling instantiation like ArrayList<type>
    
    private LinkedList<T> list = new LinkedList<T>(); // Generic type linked list
    private int tog; // Toggle between use as a stack, queue, or deque
    
    public StackQueue(int tog) { // user sets queue, stack, or deque
        this.tog = tog; // 0 = stack, 1 = queue, 2 = deque
    }
    
    public void push(T element) { // push to the stack/queue top
        list.add(element);
    }

    public T pop() { // pop method for stack: return the item at the tail of the linked list (top of the stack), remove
        if(tog == 0 || tog == 2) {
            T returnVal = list.remove(list.size()-1);// remove the tail value, get the tail value
            return returnVal;
        } else {
            throw new NoSuchMethodError("Pop method only applies for stack or deque.");
        }
    }

    public T remove() { // remove method for queue: return the item at the head (top of the queue), remove
        if(tog == 1 || tog == 2) {
            T returnVal = list.remove(0);
            return returnVal;
        } else {
            throw new NoSuchMethodError("Remove method only applies for stack or deque.");
        }
    }
    
    public T peek() {
        if(tog == 0)
            return list.get(list.size()-1);
        else if (tog == 1)
            return list.get(0);
        else
            throw new NoSuchMethodError("Must supply top argument for deque");
    }

    // overloading method for deque only: has both the queue and the stack peek behaviors
    public T peek(boolean top) { // peek the top of the deque if top == true, else peek the bottom of the deque (head of queue)
        if(tog != 2) {
            throw new NoSuchMethodError("Suppklied arguments for peek only apply to deque");
        } else {
            if(top) {return list.get(list.size()-1);}
            else {return list.get(0);}
        }
    }
}
