import java.util.ArrayDeque;
import java.util.Deque;

public class QueuesData {
    public static void main(String[] args) {

        // creation of the queue
        Deque<Integer>  queue = new ArrayDeque<>();

        // insertion at the queue
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        // print the all element of the queue
        System.out.println("Element of the queue is : " + queue);

        // print the size of queue
        System.out.println("Size of the queue: " + queue.size());

        // I want to poll of the element reomve the element
        // this is method delete the element and return it also
        System.out.println("Queue before deletion : " + queue);
        System.out.println(queue.poll());
        System.out.println("Queue after deletion : " + queue);

        // my task is to find the peek element of the queue
        System.out.println("the peek element is :" + queue.peek());

        // check queue is empty or not
//        System.out.println(queue.isEmpty());

        if (queue.isEmpty()){
            System.out.println("Queue is empty ");
        }
        else {
            System.out.println("Queue is not empty");
        }


    }
}
