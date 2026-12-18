//Another useful example of using top level inner classes
//---------------------------------------------------------------------------------
public class Parcel1 {// outer class
  class Contents {
    private int i = 11;// a private member of inner class

    public int value() {// a public method of inner class
      return i;// return the value of private member
    }
  }

  class Destination {
    private String label;// a private member of inner class

    Destination(String whereTo) {// a constructor of inner class
      label = whereTo;
    }

    String readLabel() {// a public method of inner class
      return label;// return the value of private member
    }
  }

  // Using inner classes looks just like
  // using any other class, within Parcel1:
  public void ship(String dest) {// a method of outer class
    Contents c = new Contents();// create instance of inner class
    System.out.println(c.value());// call inner class method
    Destination d = new Destination(dest);//  instance of inner class
    System.out.println(d.readLabel());// call inner class method
  }

  public static void mainship(String[] args) {
    Parcel1 p = new Parcel1();// create instance of outer class
    p.ship("Tanzania");// call outer class method
  }
}
