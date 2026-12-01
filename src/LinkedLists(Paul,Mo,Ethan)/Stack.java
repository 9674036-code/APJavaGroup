package LinkedListProject;
import java.util.LinkedList;

public class Stack { 
    
    private LinkedList<?> list = null;

    public Stack(String type) {
        if (type.equals("String")) list = new LinkedList<String>();
        else if (type.equals("Integer")) list = new LinkedList<Integer>();
        else if (type.equals("Double")) list = new LinkedList<Double>();
        else if (type.equals("Char")) list = new LinkedList<Character>();
        else if (type.equals("Boolean")) list = new LinkedList<Boolean>();

    }

    public void push(String element) {
        list.add(element);
    }

    public void push(int element) {

    }

    public void pop() {
        list.remove(0);
    }

    public String peek() {
        return list.get(0);
    }

}
