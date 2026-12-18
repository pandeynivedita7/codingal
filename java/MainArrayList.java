import java.util.ArrayList;

public class MainArrayList {
  public static void main(String[] args) {
    ArrayList<String> cars = new ArrayList<String>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add(1,"Mazda");
    String firstCar = cars.get(0);
    cars.set(0, "Toyota");
    cars.remove(0);
    cars.clear();
    cars.size();
    for(int i=0; i<cars.size(); i++){// for(String i: cars){} enhanced for loop
      System.out.println(cars.get(i));
    }
    System.out.println(cars);
  }
}