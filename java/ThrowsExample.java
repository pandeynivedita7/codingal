import java.io.*;

public class ThrowsExample {

    public static void readFile() throws IOException{

        FileReader fr = new FileReader("abc.txt");

    }

    public static void main(String[] args){

        try{

            readFile();

        }

        catch(IOException e){

            System.out.println("File Missing");

        }

    }

}