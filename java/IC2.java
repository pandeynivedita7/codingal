public class IC2 {//  outer class
  String msg = "Hello";// member of outer class
  static class Inner {// inner class
    public void doTheWork() {// inner class method
      // print member of enclosing class
      System.out.println(msg);// access member of outer class
    }
  }
  public static void main(String[] av) {
    IC2.Inner  p = new IC2.Inner();// create instance of inner class
    p.doTheWork();// call inner class method
  }
}
