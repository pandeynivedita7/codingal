public class ThrowExample {

    public static void checkAge(int age){

        if(age<18){

            throw new ArithmeticException("Not Eligible");//new ArithmeticException("Not Eligible"); keyword throw is used to throw an exception explicitly. It is used to invoke an exception manually. The throw keyword is followed by an instance of the Throwable class or any of its subclasses.

        }

        System.out.println("Eligible");

    }

    public static void main(String[] args){

        checkAge(15);

    }

}