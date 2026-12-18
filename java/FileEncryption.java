import java.io.*;

public class FileEncryption {

    // Encrypt File
    public static void encryptFile(String inputFile, String outputFile) {

        try {

            FileInputStream fis = new FileInputStream(inputFile);// Create a FileInputStream to read the input file
            BufferedInputStream bis = new BufferedInputStream(fis);// Create a BufferedInputStream to buffer the input stream for efficient reading

            FileOutputStream fos = new FileOutputStream(outputFile);// Create a FileOutputStream to write to the output file
            BufferedOutputStream bos = new BufferedOutputStream(fos);// Create a BufferedOutputStream to buffer the output stream for efficient writing

            int data;// Declare an integer variable to hold the data read from the input file

            while ((data = bis.read()) != -1) {// Read data from the input file until the end of the file is reached

                bos.write(data + 5);      // Encryption 

            }

            bis.close();// Close the BufferedInputStream to release system resources
            bos.close();//  Close the BufferedOutputStream to release system resources

            System.out.println("File encrypted successfully.");//   

        }

        catch (IOException e) {// Catch any IOException that occurs during file operations

            System.out.println("Error : " + e.getMessage());

        }

    }

    // Decrypt File
    public static void decryptFile(String inputFile, String outputFile) {

        try {

            FileInputStream fis = new FileInputStream(inputFile);// Create a FileInputStream to read the input file
            BufferedInputStream bis = new BufferedInputStream(fis);// Create a BufferedInputStream to buffer the input stream for efficient reading

            FileOutputStream fos = new FileOutputStream(outputFile);//  Create a FileOutputStream to write to the output file
            BufferedOutputStream bos = new BufferedOutputStream(fos);// Create a BufferedOutputStream to buffer the output stream for efficient writing

            int data;

            while ((data = bis.read()) != -1) {

                bos.write(data - 5);      // Decryption

            }

            bis.close();
            bos.close();

            System.out.println("File decrypted successfully.");

        }

        catch (IOException e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    public static void main(String[] args) {

        encryptFile("input.dat", "encrypted.dat");

        decryptFile("encrypted.dat", "original.dat");

    }

}