public class TemperatureCheck {
    public static void main(String[] args) {
        int temperature = 85;

        if (temperature > 80) {
            System.out.println("It's hot outside. Stay hydrated!");
        } else if (temperature >= 32) { // Use 'else if' so only one weather message prints
            System.out.println("It's warm enough to go outside.");
        } else {
            System.out.println("It's freezing outside, stay warm!");
        }

        System.out.println("Have a nice day!");
    }
