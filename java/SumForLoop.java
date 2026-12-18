public class SumForLoop
{
    public static void main(String[] args)
    {
        int MIN = 1;
        int MAX = 10;
        int sum = 0;
        
        for(int i = MIN; i <= MAX; i++) {
            sum += i;// sum= sum+i 1 3 6 10
        }
        System.out.println("The sum was " + sum);
    }
}