import java.util.*;

public class StackDemo {
    public static void main(String[] args) {

        // Stack = Last In First Out (LIFO)
        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println("Stack: " + st);

        // Remove top
        System.out.println("Popped: " + st.pop());

        // Top element
        System.out.println("Top: " + st.peek());

        System.out.println("After pop: " + st);
    }
}