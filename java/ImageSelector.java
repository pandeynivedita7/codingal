//Math.random() returns a double value greater than or equal to 0.0 and less than 1.0
//Math.random()*arrayname.length max length of the array
//Math.floor() returns the largest integer less than or equal to the argument
//(int)Math.floor(Math.random()*arrayname.length) returns a random index of the array   
//Math.ceil() returns the smallest integer greater than or equal to the argument
//Math.floor(Math.random()*arrayname.length) returns a random index of the array double value type casting to integer
public class ImageSelector {
    public static void main(String[] args) {
        String[] images = {"cat.jpg", "puppy.jpg", "reindeer.jpg", "bear.jpg"};

        // 1. Print a specific image (adjust the index to match its spot in your array)
        int index = 1; // Index 1 prints "puppy.jpg" in this example
        System.out.println(images[index]);

        // 2. Pick a random image using the array's length as max
        int randomIndex = (int)(Math.random() * images.length);
        System.out.println(images[randomIndex]);
    }
}

