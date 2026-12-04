// Mo Spiegel | 4B | 12/3/26

import java.util.LinkedList;

public class Deque<T> { // T is set as the tpye of the Deque: this is actually the syntax controling instantiation like ArrayList<type>
    
    private LinkedList<T> list = new LinkedList<T>();
    
    public Deque(T... initVals) { // ... takes as many user args as supplied
        for(int i = 0; i < initVals.length; i++) {
            list.add(initVals[i]);
        }
    }

    public void push(T element) { // push to the deque tail (queue and stack behavior)
        list.add(element);
    }

    public void pushTop(T element) { // push to the deque head (unrestricted deque behavior)
        list.addFirst(element);
    }

    public T pop() { // pop method for stack: return the item at the tail of the linked list (top of the stack), remove
        T returnVal = list.remove(list.size()-1); // pop from the tail/end of linked list
        return returnVal;
    }

    public T remove() { // remove method for queue: return the item at the head of the linked list (top of the queue), remove
        T returnVal = list.remove(0);
        return returnVal;
    }
    
    public T peekStart() { // peak from the head of the linked list (queue behavior)
        return list.get(0);
    }

    public T peekEnd() { // peek from the tail of the linked list (stack behavior)
        return list.get(list.size()-1);
    }

    public boolean isEmpty() { // determine whether the stack/queue/deque is empty
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }

    public LinkedList<T> getLinkedList() {
        return list;
    }
}
