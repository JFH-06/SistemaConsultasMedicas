package containers;
public class Stack<E> {
    
    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<E> top;
    private int size;
    
    public Stack(){
        this.top = null;
        this.size = 0;   
    }

    public int size() {return size;}

    public boolean isEmpty() { return size == 0;}

    public void push(E data){
        Node<E> newNode = new Node<>(data);
        
        newNode.next = top;
        top = newNode;
        size++;
    }

    public E pop(){
        if(top == null){ return null;}

        E data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public E peek() {
        return (top != null) ? top.data : null;
    }

    public void printAll() {
        if (top == null) {
            System.out.println("  no recent consultas");
            return;
        }
        Node<E> current = top;
        int pos = 1;
        while (current != null) {
            System.out.println("  " + pos++ + ". " + current.data);
            current = current.next;
        }
    }
}
