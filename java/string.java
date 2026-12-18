/* String concatentaion +
String s1="Hello";
String s2="World";
String s3=s1+s2; // s3 will be "HelloWorld"
*/
/* Comparison of two strings using equals() method
String s1="Hello";
String s2="hello";
boolean isEqual=s1.equals(s2); // isEqual will be false
boolean isEqualIgnoreCase=s1.equalsIgnoreCase(s2); // isEqualIgnoreCase will be true
Case conversion methods: toUpperCase(), toLowerCase()
String s1="Hello";
String upperCase=s1.toUpperCase(); // upperCase will be "HELLO"
String lowerCase=s1.toLowerCase(); // lowerCase will be "hello"
*/

public class StringDemo {
    public static void main(String[] args) {
        // String concatenation
        String s1 = "Hello";
        String s2 = "World";
        String s3 = s1 + s2; // Concatenation using +
        
        System.out.println("Concatenated String: " + s3); // Output: HelloWorld
        
        // Comparison of two strings
        boolean isEqual = s1.equals(s2); // Case-sensitive comparison
        boolean isEqualIgnoreCase = s1.equalsIgnoreCase(s2); // Case-insensitive comparison
        
        System.out.println("Are strings equal (case-sensitive)? " + isEqual); // Output: false
        System.out.println("Are strings equal (case-insensitive)? " + isEqualIgnoreCase); // Output: true
        
        // Case conversion methods
        String upperCase = s1.toUpperCase(); // Convert to uppercase
        String lowerCase = s1.toLowerCase(); // Convert to lowercase
        
        System.out.println("Uppercase: " + upperCase); // Output: HELLO
        System.out.println("Lowercase: " + lowerCase); // Output: hello
    }
}
