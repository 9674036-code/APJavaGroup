// Mo Spiegel | 4B | 12/3/26

public class Stack<T> extends Deque<T> {
    
    public Stack(T... initVals) {
        super(initVals);
    }

    // override any non-stack applicable inherited methods, throw error if called
    public T remove() {
        throw new NoSuchMethodError("method 'remove' does not exist for stack (only available for queue or deque)");
    }

    public T peekStart() {
        throw new NoSuchMethodError("method 'peekStart' does not exist for stack (only available for queue or deque");
    }

    public void pushTop(T element) { 
        throw new NoSuchMethodError("method 'pushTop' does not exist for stack (only available for deque");
    }

    public T peek() {
        return super.peekEnd();
    }
}
