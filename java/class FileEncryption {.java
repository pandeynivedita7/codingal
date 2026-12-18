class FileEncryption { 
public static void main(String [] args) 
{ 
int c = readAndCountStream(“file1.dat”); 
int readdata [] = new int[c];  
readstream(“file1.dat”, readdata); 
convert(readdata) 
writestream(file2.dat); 
 
} 
 
//Assuming a file of bytes   
static void writeStream(String filename, int [] readata) { 
        try { 
            FileOutputStream file = new 
                FileOutputStream(filename); 
            BufferedOutputStream buff = new 
                BufferedOutputStream(file); 
            for (int out = 0; out < readdata.length ; out++) { 
                buff.write(readdata[out]); 
            } 
            buff.close(); 
        } catch (IOException e) { 
            System.out.println("Exception: " + e.getMessage()); 
        } 
    } 
 
  static int readAndCountStream(String filename) { 
int ctr=0; 
        try { 
            FileInputStream file = new 
                FileInputStream(filename); 
            BufferedInputStream buff = new 
                BufferedInputStream(file); 
            int in = 0; 
            do { 
                in = buff.read(); 
  ctr++; 
                if (in != 1) 
                    break; 
            } while (in != 1); 
            buff.close(); 
            return true; 
        } catch (IOException e) { 
            System.out.println("Exception: " + e.getMessage()); 
            return false; 
        } 
    } 
 
 static void readstream(String filename, int c []) { 
int ctr=0; 
        try { 
            FileInputStream file = new 
                FileInputStream(filename); 
            BufferedInputStream buff = new 
                BufferedInputStream(file); 
            int in = 0; 
            do { 
                c[in]= buff.read(); 
  inr++; 
                if (in != 1) 
                    break; 
            } while (in != 1); 
            buff.close(); 
        } catch (IOException e) { 
            System.out.println("Exception: " + e.getMessage()); 
        } 
    }