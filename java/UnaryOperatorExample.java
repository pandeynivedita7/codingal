/*| Operator | Meaning     |
| -------- | ----------- |
| +        | Positive    |
| -        | Negative    |
| ++       | Increment steps 1  |
| --       | Decrement step 1  |
| !        | Logical NOT  true false|
unary operator that perform 1 operation 1 binary input
binary operator +=>=<= && || */
public class UnaryOperatorExample {
    public static void main(String[] args) {
        int a = 10;
        boolean result = true;
        a++;
        a--;

        System.out.println(a);
         

        System.out.println(!result);
    }
}