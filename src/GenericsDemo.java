//LAB 11:INTRODUCTION TO GENERICS
import java.util.ArrayList;
import java.util.List;

// 1. Generic Pair<K,V>
class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() { return key; }
    V getValue() { return value; }
}

// 4. Generic Stack
class GenericStack<T> {
    private ArrayList<T> stack = new ArrayList<>();

    void push(T item) { stack.add(item); }
    T pop() {
        if(stack.isEmpty()) return null;
        return stack.remove(stack.size() - 1);
    }
    boolean isEmpty() { return stack.isEmpty(); }
}

public class GenericsDemo {
    // 2. Generic method to print any List<T>
    public static <T> void printList(List<T> list) {
        for(T item : list) System.out.print(item + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Age", 20);
        System.out.println(p.getKey() + ": " + p.getValue());

        List<String> names = List.of("Alice", "Bob", "Ahmed");
        printList(names);

        GenericStack<Integer> st = new GenericStack<>();
        st.push(1); st.push(2); st.push(3);
        System.out.println("Popped: " + st.pop());

        // 3. Type Safety demo
        ArrayList rawList = new ArrayList(); // no generics = warning
        rawList.add("Text");
        rawList.add(123); // compiles but risky

        ArrayList<String> safeList = new ArrayList<>(); // generic
        safeList.add("Text");
        // safeList.add(123); // COMPILE ERROR - prevents bugs
    }
}