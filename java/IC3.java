public class IC3 {// outer class
  String msg = "Hello";// member of outer class
  void doWork() {// outer class method
  	class Inner {// inner class
	    public void doTheWork() {// inner class method
	      // print member of enclosing class
	      System.out.println(msg);// access member of outer class
	    }
	}
    Inner i = new Inner();// create instance of inner class
    i.doTheWork();// call inner class method
    msg = "Goodbye";// change member of outer class
    i.doTheWork();// call inner class method
  }
  public static void main(String[] av) {
    IC3  p = new IC3();// create instance of outer class
    p.doWork();// call outer class method
  }
}