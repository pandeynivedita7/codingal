//Returning a reference to a inner class
//---------------------------------------------------------------------------------
public class Parcel2 {// outer class
  class Contents {// inner class
    private int i = 11;// inner class member

    public int value() {// inner class method
      return i;
    }
  }

  class Destination {// inner class
    private String label;

    Destination(String whereTo) {
      label = whereTo;
    }

    String readLabel() {
      return label;
    }
  }

  public Destination to(String s) {
    return new Destination(s);
  }

  public Contents cont() {
    return new Contents();
  }

  public void ship(String dest) {
    Contents c = cont();
    Destination d = to(dest);
    System.out.println(d.readLabel());
  }

  public static void mainawt(String[] args) {
    Parcel2 p = new Parcel2();
    p.ship("Tanzania");
    Parcel2 q = new Parcel2();
    // Defining references to inner classes:
    Parcel2.Contents c = q.cont();
    Parcel2.Destination d = q.to("Borneo");
  }
}//