public class Countries {
    public static void main(String[] args) {
        // 1. Create and initialize the 4 parallel arrays
        String[] countries = {
            "China", "Egypt", "France", "Germany", "India",
            "Japan", "Kenya", "Mexico", "United Kingdom", "United States"
        };

        String[] capitals = {
            "Beijing", "Cairo", "Paris", "Berlin", "New Delhi",
            "Tokyo", "Nairobi", "Mexico City", "London", "Washington D.C."
        };

        String[] languages = {
            "Chinese", "Arabic", "French", "German", "Hindi",
            "Japanese", "Swahili", "Spanish", "English", "English"
        };

        String[] images = {
            "China.jpg", "Egypt.jpg", "France.jpg", "Germany.jpg", "India.jpg",
            "Japan.jpg", "Kenya.jpg", "Mexico.jpg", "UK.jpg", "US.jpg"
        };

        // 2. Choose a random index from 0 to countries.length - 1
        int index = (int)(Math.random() * countries.length);

        // 3. Print the corresponding values using the same index
        System.out.println("Country: " + countries[index]);
        System.out.println("Capital: " + capitals[index]);
        System.out.println("Language: " + languages[index]);
        printHTMLimage(images[index]);
    }

    // Helper method provided by CSAwesome to display the map image
    public static void printHTMLimage(String filename) {
        String baseURL = "https://githubusercontent.com";
        System.out.print("<img src=\"" + baseURL + filename + "\">");
    }
}
