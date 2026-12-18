/* string s="Hello";
int pos1=s.indexOf('e'); // pos1 will be 1
int pos2=s.indexOf('l'); // pos2 will be 2 (first occurrence of 'l')
int pos3=s.indexOf('o'); // pos3 will be 4
int pos4=s.indexOf('ello'); // pos4 4
int pos5=s.indexOf('a'); // pos5 will be -1 (character not found)

lastindexof() method returns the index of the last occurrence of a specified character or substring in a string. If the character or substring is not found, it returns -1.
String s="banana";
int lastPos1=s.lastIndexOf('a'); // lastPos1 will be 5

index('a') output as index number
contains() method checks if a string contains a specified character or substring. It returns true if the character or substring is found, and false otherwise.
String s="Hello World";
boolean hasSubstring=s.contains("World"); // hasSubstring will be true
*/

public class Searchinginstring {
    public static void main(String[] args) {
        String s = "Hello";
        
        // Using indexOf() method
        int pos1 = s.indexOf('e'); // pos1 will be 1
        int pos2 = s.indexOf('l'); // pos2 will be 2 (first occurrence of 'l')
        int pos3 = s.indexOf('o'); // pos3 will be 4
        int pos4 = s.indexOf("ello"); // pos4 will be 1 (substring "ello" starts at index 1)
        int pos5 = s.indexOf('a'); // pos5 will be -1 (character not found)
        
        System.out.println("Index of 'e': " + pos1);
        System.out.println("Index of 'l': " + pos2);
        System.out.println("Index of 'o': " + pos3);
        System.out.println("Index of \"ello\": " + pos4);
        System.out.println("Index of 'a': " + pos5);
        
        // Using lastIndexOf() method
        String str = "banana";
        int lastPos1 = str.lastIndexOf('a'); // lastPos1 will be 5
        
        System.out.println("Last index of 'a' in \"banana\": " + lastPos1);
    }
}