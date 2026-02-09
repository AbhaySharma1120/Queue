import java.util.Queue;

class QueueMethod1{
    int front, rear;
    int capacity;
    int[] array;

    QueueMethod1(int cap){
        capacity = cap;
        front = -1;
        rear = -1;
        array = new int[capacity];
    }
    boolean isFull(){
        if(rear == capacity-1){
            System.out.println("Overflow, cant't Enqueue");
        }
        return(rear == capacity-1);
    }
    boolean isEmpty(){
        if(front == -1){
            System.out.println("Underflow, can't Dequeue");
        }
        return(front == -1);
    }
    void enqueue(int item){
        if(isFull()){
            return;
        }
        if(front == -1){
            front = 0;
        }
        rear++;
        array[rear] = item;
        System.out.println(item + " enqueue to Queue");
    }
    int dequeue(){
        if(isEmpty()){
            return Integer.MIN_VALUE;
        }
        int item = array[front];
        front++;
        if(front > rear){
            front = rear - 1;
        }
        System.out.println(item + " dequeue from the Queue");
        return item;
    }
    int front(){
        if(isEmpty()){
            return Integer.MIN_VALUE;
        }
        return array[front];
    }
    int rear(){
        if(isEmpty()){
            return Integer.MIN_VALUE;
        }
        return array[rear];
    }
}
class Temp{
    public static void main(String[] args) {
        QueueMethod1 queue = new QueueMethod1(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        queue.dequeue();
        queue.dequeue();

        System.out.println("Front: " + queue.front());
        System.out.println("Rear: " + queue.rear());
    }
}