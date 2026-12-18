/*LIFO*/
import java.util.Stack;

Stack<String> books = new Stack<>();//(empty)
books.push("Book 1");// Stack.push(element) adds an element to the top of the stack
books.push("Book 2");
books.pop(); // Stack.pop() removes and returns the top element of the stack
String book=books.pop();
System.out.println(book);
//peek() method returns the top element of the stack without removing it
String topBook = books.peek();