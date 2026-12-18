//Nesting Nesting Nesting Inner classes
//---------------------------------------------------------------------------------
public class MultiNestingAccess {// outer class
  public static void main(String[] args) {
    MNA mna = new MNA();// create instance of outer class
    MNA.A mnaa = mna.new A();// create instance of inner1 class  
    MNA.A.B mnaab = mnaa.new B();// create instance of inner2 class
    mnaab.h();
  }
} 
class MNA {
  private void f() {// outer class method
  }

  class A {
    private void g() {    // inner1 class method
    }

    public class B {// inner2 class method
      void h() {
        g();
        f();
      }
    }
  }
}
