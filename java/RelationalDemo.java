public class RelationalDemo {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("-------------------------");

        // Equal to
        System.out.println("Is x equal to y? (x == y)                 : " + (x == y));

        // Not equal to
        System.out.println("Is x not equal to y? (x != y)             : " + (x != y));

        // Greater than
        System.out.println("Is x greater than y? (x > y)              : " + (x > y));

        // Less than
        System.out.println("Is x less than y? (x < y)                 : " + (x < y));

        // Greater than or equal to
        System.out.println("Is x greater than or equal to 10? (x >= 10): " + (x >= 10));

        // Less than or equal to
        System.out.println("Is y less than or equal to 20? (y <= 20)  : " + (y <= 20));
    }
}