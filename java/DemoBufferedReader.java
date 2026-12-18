import java.io.*;

public class DemoBufferedReader {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("student.txt"));// create a buffered reader object to read from the file student.txt

        String line;// create a string variable to hold each line read from the file

        while((line = br.readLine()) != null){// read each line from the file until the end of the file is reached

            System.out.println(line);// print the line to the console

        }

        br.close();// close the buffered reader object to free up system resources

    }
}