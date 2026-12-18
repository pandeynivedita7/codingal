// Generic class with bounded type
class Stats<T extends Number> {

    T[] nums;

    // Constructor
    Stats(T[] o) {
        nums = o;
    }

    // Calculate average
    double average() {

        double sum = 0.0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i].doubleValue();
        }

        return sum / nums.length;
    }
}

// Driver class
public class BoundsDemo {

    public static void main(String[] args) {

        Integer inums[] = {1, 2, 3, 4, 5};

        Stats<Integer> iob =
                new Stats<Integer>(inums);

        System.out.println("Integer Average = "
                + iob.average());

        Double dnums[] =
                {1.1, 2.2, 3.3, 4.4, 5.5};

        Stats<Double> dob =
                new Stats<Double>(dnums);

        System.out.println("Double Average = "
                + dob.average());
    }
}