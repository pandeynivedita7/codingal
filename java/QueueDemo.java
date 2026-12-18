import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {

        Queue<String> customers = new LinkedList<>();

        customers.offer("Maria");
        customers.offer("James");
        customers.offer("Sarah");

        System.out.println("Queue : " + customers);

        System.out.println("Removed : " + customers.poll());

        System.out.println("Front Customer : " + customers.peek());

        System.out.println("Queue after operations : " + customers);
    }
}