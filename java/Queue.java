/*FIFO*/
import java.util.LinkedList;
import java.util.Queue;

Queue<String> customers = new LinkedList<String>();
customers.offer("Maria");
customers.offer("James");
customers.offer("Sarah");
Customers.poll(); // Queue.poll() removes and returns the head of the queue
System.out.println(customers.peek()); // Queue.peek() returns the head of the queue without removing it
