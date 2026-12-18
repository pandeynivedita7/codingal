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

    // Compare averages using wildcard
    boolean sameAvg(Stats<?> ob) {

        if (average() == ob.average())
            return true;

        return false;
    }
}

// Driver class
public class WildcardDemo {

    public static void main(String[] args) {

        Integer inums[] = {1,2,3,4,5};
        Stats<Integer> iob = new Stats<>(inums);

        Double dnums[] = {1.1,2.2,3.3,4.4,5.5};
        Stats<Double> dob = new Stats<>(dnums);

        Float fnums[] = {1.0F,2.0F,3.0F,4.0F,5.0F};
        Stats<Float> fob = new Stats<>(fnums);

        System.out.println("Average of Integer = " + iob.average());
        System.out.println("Average of Double = " + dob.average());
        System.out.println("Average of Float = " + fob.average());

        System.out.print("Integer and Double ");

        if(iob.sameAvg(dob))
            System.out.println("have same average.");
        else
            System.out.println("have different averages.");

        System.out.print("Integer and Float ");

        if(iob.sameAvg(fob))
            System.out.println("have same average.");
        else
            System.out.println("have different averages.");
    }
}   

/*Unbounded (<?>)
Upper bounded (<? extends Number>)
Lower bounded (<? super Integer>)*/