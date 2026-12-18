/* FileInputStream fis = new FileInputStream("data.txt");
FileOutputStream fos = new FileOutputStream("data.txt");
BufferedReader br = new BufferedReader(new FileReader("test.txt")); */

import java.io.FileWriter;

public class DemofileWriter {

    public static void main(String[] args) throws Exception {// exception is thrown because FileWriter constructor can throw IOException

        FileWriter fw = new FileWriter("student.txt");// create a file writer object to write to the file student.txt

        fw.write("John\n");// write "John" to the file and add a new line
        fw.write("Doe\n");// write "Doe" to the file and add a new line 
        
        fw.write("90");// write "90" to the file

        fw.close();

    }
}