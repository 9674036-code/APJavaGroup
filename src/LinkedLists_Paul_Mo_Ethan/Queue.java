// Mo Spiegel | 4B | 12/3/26

public class Queue<T> extends Deque<T> {
    
    public Queue(T... initVals) {
        super(initVals);
    }

    // override any non-queue applicable inherited methods, throw error if called
    public T pop() {
        throw new NoSuchMethodError("method 'pop' does not exist for queue (only available for stack or deque)");
    }

    public T peekEnd() {
        throw new NoSuchMethodError("method 'peekEnd' does not exist for queue (only available for stack or deque");
    }

    public void pushTop(T element) { 
        throw new NoSuchMethodError("method 'pushTop' does not exist for queue (only available for deque");
    }

    public T peek() {
        return super.peekStart();
    }

}
