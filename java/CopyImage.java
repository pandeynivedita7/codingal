import java.io.*;

public class CopyImage {

    public static void main(String[] args) throws Exception {

        FileInputStream fis =
        new FileInputStream("image.jpg");// create a file input stream object to read from the file image.jpg

        FileOutputStream fos =
        new FileOutputStream("copy.jpg");// create a file output stream object to write to the file copy.jpg

        int data;// create an integer variable to hold each byte read from the input stream

        while((data=fis.read())!=-1){// read each byte from the input stream until the end of the file is reached   

            fos.write(data);

        }

        fis.close();
        fos.close();

    }
}