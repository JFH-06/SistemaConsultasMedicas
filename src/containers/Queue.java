package containers;
public class Queue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    public int size() {return size;}
    public boolean isEmpty(){ return size == 0;}


    private Node<T> front;
    private Node<T> rear;
    private int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = rear = newNode;
        }
        else{
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    
    public T dequeue(){
        if(front == null){return null;}
        
        T data = front.data;
        front = front.next;
        if( front == null) {
            rear = null;
        }
        size--;
        return data;
    }   

    public T peek(){
        if( front != null){ return front.data;}

        else{
            return null;
        }

    }

    public void printAll() {
        if( front == null){
            System.out.println(" No patients waiting");
        }

        Node<T> current = front;
        int pos = 1;
        while (current != null){
            System.out.println("   " + pos++ + ".  " + current.data);
            current = current.next;
        }
    }
}
