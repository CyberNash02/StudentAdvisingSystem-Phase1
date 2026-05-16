
// A single "box" that holds data and points to the next box
public class Node<T> {

    public T data;       // the actual value stored
    public Node<T> next; // pointer to the next node

    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}