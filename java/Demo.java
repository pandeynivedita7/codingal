import java.io.File;

public class Demo {
    public static void main(String[] args) {

        File file = new File("student.txt");// create a file object

        System.out.println(file.exists());

    }
}