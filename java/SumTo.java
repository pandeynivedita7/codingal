public class SumTo {// program name Sumto
    public static void main(String[] args) {
        int num = 10;// last number to sum to
        int i = 1;// starting number
        int sum = 0;// result of the sum

        while (true) {// infinite loop
            sum += i;// sum= sum+i 1 3 6 10 
            System.out.println("Sum: " + sum);
            if (sum > num) {// check if sum is greater than num
                System.out.println("Result: " + i);
                break;// keywords 1st break out of loop continue to next statement pass
            }
            i++;
        }
    }
}