public class QueueUsingArray {

    static class MyQueue{
        int[] arr;
        int front;
        int rear;
        int size;
        int capcity;
        int n;

        // constructor
        public MyQueue(int n){
            arr = new int[n];
            capcity = n;
            front = 0;
            rear = -1;
        }

        public boolean isEmpty(){
            if(size ==0){
                return  true;
            }
            else {
                return false;
            }
        }

        // check if queue is full
        public boolean isFull(){
            // you can not apply this conditions size == capcity
            if(rear == capcity-1){
                return  true;
            }
            else {
                return false;
            }
        }

        // Insert Element at rear
        public boolean enqueue(int x){
             if(isFull()){
                 return false;
             }
             else {
                 rear++;
                 arr[rear] = x;
                 size++;

                 return true;
             }
        }

        // Deletion Element at front
        public int dequeue(){
            if(isEmpty()){
                return -1;
            }
            else {
                int removedValue = arr[front];
                arr[front] = -1;
                front++;
                size--;
                return removedValue;
            }
        }

        // want front element
        public int getFront(){
            if(isEmpty()){
                return -1;
            }
            else {
                return arr[front];
            }
        }

        // get rear element
        public int getRear(){
            if(isEmpty()){
                return  -1;
            }
            else {
                return arr[rear];
            }
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front " + q.getFront());
        System.out.println("Rear " + q.getRear());
        System.out.println("Empty " + q.isEmpty());
        System.out.println("Full " + q.isFull());

        System.out.println("Deleted Element is " + q.dequeue());
    }
}
