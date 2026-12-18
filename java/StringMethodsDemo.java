public class StringMethodsDemo {
    public static void main(String[] args) {

        String str1 = "Hello Java";
        String str2 = "Programming";
        String str3 = "hello java";

        // length()
        System.out.println("Length: " + str1.length());

        // charAt()
        System.out.println("Character at index 4: " + str1.charAt(4));

        // concat()
        System.out.println("Concatenation: " + str1.concat(" World"));

        // equals()
        System.out.println("Equals: " + str1.equals(str3));

        // equalsIgnoreCase()
        System.out.println("Equals Ignore Case: " + str1.equalsIgnoreCase(str3));

        // compareTo()
        System.out.println("Compare To: " + str1.compareTo(str2));

        // toUpperCase()
        System.out.println("Uppercase: " + str1.toUpperCase());

        // toLowerCase()
        System.out.println("Lowercase: " + str1.toLowerCase());

        // substring()
        System.out.println("Substring (6): " + str1.substring(6));
        System.out.println("Substring (0,5): " + str1.substring(0, 5));

        // contains()
        System.out.println("Contains 'Java': " + str1.contains("Java"));

        // startsWith()
        System.out.println("Starts with 'Hello': " + str1.startsWith("Hello"));

        // endsWith()
        System.out.println("Ends with 'Java': " + str1.endsWith("Java"));

        // indexOf()
        System.out.println("Index of 'J': " + str1.indexOf('J'));// 1st occurrence

        // lastIndexOf()
        System.out.println("Last index of 'a': " + str1.lastIndexOf('a'));// last occurrence

        // replace()
        System.out.println("Replace a with o: " + str1.replace('a', 'o'));// replaces all occurrences of 'a' with 'o'

        // trim()
        String s = "   Java Programming   ";
        System.out.println("Trim: " + s.trim());// removes leading and trailing spaces

        // isEmpty()
        String empty = "";
        System.out.println("Is Empty: " + empty.isEmpty());

        // toCharArray()
        char arr[] = str1.toCharArray();
        System.out.print("Character Array: ");
        for (char c : arr) {
            System.out.print(c + " ");
        }
        System.out.println();

        // split()
        String fruits = "Apple,Mango,Banana";
        String[] f = fruits.split(",");
        System.out.println("Split String:");
        for (String fruit : f) {
            System.out.println(fruit);
        }

        // valueOf()
        int num = 100;
        String strNum = String.valueOf(num);
        System.out.println("Value Of: " + strNum);

        // join()
        String joined = String.join("-", "Java", "Python", "C++");
        System.out.println("Join: " + joined);

        // repeat() (Java 11+)
        System.out.println("Repeat: " + "Hi ".repeat(3));

    }
}