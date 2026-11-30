import java.util.ArrayDeque;
import java.util.Deque;

public class MyCircular {

    static class MyCircularQueue{
        // data members
        int [] arr;
        int front;
        int rear;
        int size;
        int capacity;

        // constructor
        public MyCircularQueue(int n){
            arr = new int[n];
            capacity = n;
            size = 0;
            front = 0;
            rear = -1;
        }

        // Insert element at rear
        public boolean enqueue(int x){
            if(isFull()){
                return false;
            }
            else{
                rear = (rear + 1)%capacity;
                arr[rear] =  x;
                size++;
                return true;
            }
        }

        // Remove element from front
        public int dequeue(){
            if(isEmpty()){
                return -1;
            }
            else{
                int removedElement = arr[front];
                arr[front] = -1;
                front = (front+1)%capacity;
                size--;
                return removedElement;
            }
        }
//        check if queue is empty or not
        public boolean isEmpty(){
            if(size == 0){
                return true;
            }
            else {
                return false;
            }
        }
        //            check if quue is full
        public boolean isFull(){
            if(size == capacity){
                return true;

            }
            else{
                return false;
            }
        }

        // get front eleemnt
        public int getFront(){
            if(isEmpty()){
                return  -1;

            }
            else {
                return arr[front];
            }
        }

        // get rear element
        public int getRear(){
            if(isEmpty()){
                return -1;
            }else{
                return arr[rear];
            }
        }
        // return size of the queue
        public int getSize(){
            return this.size;
        }
    }

    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();
        dq.offer(10);

        System.out.println(dq.offerFirst(20));
        // 20 , 10
        dq.offerLast(30);
        //20,10, 30
        // front = 20;
        // rear = 30

        dq.pollLast();
        // 20 ,10
        // front = 20,
        // rear = 10
        // this is give front
        System.out.println(dq.peekFirst());

        // this is give rear
        System.out.println(dq.peekLast());

        System.out.println(dq.pollFirst());
        System.out.println(dq.peekFirst());
        System.out.println(dq.peekLast());



//        MyCircularQueue q = new MyCircularQueue(5);
//        System.out.println(q.enqueue(5));
//        System.out.println(q.enqueue(15));
//        System.out.println(q.enqueue(52));
//        System.out.println(q.enqueue(54));
//        System.out.println(q.enqueue(56));
//        System.out.println("Removed Element: " + q.dequeue());
//
//
//
//        System.out.println("Front :" + q.getFront());
//        System.out.println("Rear :" + q.getRear());
//        System.out.println("Empty :" + q.isEmpty());
//        System.out.println("Full :" + q.isFull());
//
//        System.out.println("Removed Element: " + q.dequeue());
    }
}
