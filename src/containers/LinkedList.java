package containers;


public class LinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public int size(){return size;}

    public boolean isEmpty(){return size ==0;}

    public void add(T data){
        Node<T> newNode = new Node<>(data);
        
        if(head == null) {
            head = tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public boolean remove(T target){
        if(head == null) {return false;}

        if(head.data.equals(target)){

            if(head == null){
                tail = null;
                size--;
                return true;
            }
        }
        Node<T> current = head;
        while ( current.next != null) {

            if(current.next.data.equals(target)){

                if(current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;

                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void printAll(){

        if(head == null){
            System.out.println(" Empty list");
            return;
        }
        Node<T> current = head;
        int index = 1;

        while(current != null){
            System.out.println("  " + index++ + ". " + current.data);
            current = current.next;
        }


    }
}
