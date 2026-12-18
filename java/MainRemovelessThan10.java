/* remove numbert less then 10 collection
ArrayList iterator Interger
while condition any loop
if(i<10)
iterator var.remove()*/
import java.util.ArrayList;
import java.util.Iterator;

public class MainRemovelessThan10 {
  public static void main(String[] args) {
    ArrayList<Integer> numbers = new ArrayList<Integer>();//var numbers = new ArrayList<Integer>();
    numbers.add(12);//numbers.add(1);
    numbers.add(8);//
    numbers.add(2);
    numbers.add(23);
    Iterator<Integer> it = numbers.iterator();//loop through the collection
    while(it.hasNext()) {// while(condition true){SOP} hasNext() return true if next element is present
      Integer i = it.next();
      if(i < 10) {
        it.remove();
      }
    }
    System.out.println(numbers);
  }
}