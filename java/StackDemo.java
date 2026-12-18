import java.util.Stack;

public class StackDemo {

    public static void main(String[] args) {

        Stack<String> books = new Stack<>();

        books.push("Book A");
        books.push("Book B");
        books.push("Book C");

        System.out.println("Stack : " + books);

        System.out.println("Removed : " + books.pop());

        System.out.println("Top Element : " + books.peek());

        System.out.println("Stack after operations : " + books);
    }
}
/*[Book A,Book B, Book C]
Book C
Book B
Book A, Book B
isEmpty : false
SIze() return int
Searc(element) return int -1 if not found, else return position of element from top of stack
Clear() remove all elements from stack
*/