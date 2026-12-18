import java.io.FileReader;

public class DemoFileReader {

    public static void main(String[] args) throws Exception {

        FileReader fr = new FileReader("student.txt");

        int ch;

        while((ch = fr.read()) != -1){

            System.out.print((char)ch);

        }

        fr.close();

    }
}