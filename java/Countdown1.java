public class Countdown1 {
    public static void main(String[] args) {
        int i = 5;
        System.out.println("Initiating countdown:");
        while (i >= 0) {// while(condition){ stmt}
            System.out.println(i + "...");// print stmt value of i
            i--;// decrement operator decremting i by 1
        }
        System.out.println("Blastoff!");
    }
}