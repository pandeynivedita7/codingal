
//Inner Classes
//A simple example of a top level inner class
//---------------------------------------------------------------------------------
public class IC1 {// outer class
  String msg = "Hello";// member of outer class
  void doWork() {// outer class method
    Inner i = new Inner();// create instance of inner class
    i.doTheWork();// call inner class method
    msg = "Goodbye";// change member of outer class
    i.doTheWork();// call inner class method
  }
  class Inner {// inner class
    public void doTheWork() {// inner class method
      // print member of enclosing class
      System.out.println(msg);// access member of outer class
    }
  }
  public static void main(String[] av) {// main method
    IC1  p = new IC1 ();// create instance of outer class
    p.doWork();// call outer class method
  }
}