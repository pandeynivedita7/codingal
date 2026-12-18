/* java strings is not datatype
 strings immutable 
 string class 
  String str1="Hello, World!" Using string literal
  Methods (length(), charAt(), substring(), etc.)
  String s="Hello";
  int len=s.length(); // len will be 5 Index value start from 0
  System.out.println("Length of string: " + len); // Output: Length of string: 5
  char ch=s.charAt(1);
  length start from 1 particular char from string what you require index value start from 0
() methods of the String class variablename.methodname()
  substring() method is used to extract a part of the string. It takes two parameters: the starting index (inclusive) and the ending index (exclusive). For example, s.substring(1, 4) will return "ell" from the string "Hello".
Methods: substring(beginIndex), substring(beginIndex, endIndex)
String substring = s.substring(1, 4); // substring will be "ell" 1,3
  */
public class Strings {
    public static void main(String[] args) {
        // Creating a string using string literal
        String str1 = "Hello, World!";
        
        // Using methods of the String class
        int length = str1.length(); // Get the length of the string
        char charAtIndex5 = str1.charAt(5); // Get the character at index 5
        String substring = str1.substring(7, 12); // Get a substring from index 7 to 11
        
        // Printing the results
        System.out.println("String: " + str1);
        System.out.println("Length of string: " + length);
        System.out.println("Character at index 5: " + charAtIndex5);
        System.out.println("Substring from index 7 to 11: " + substring);
    }
