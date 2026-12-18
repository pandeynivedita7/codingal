public class Hello {

    public native void message(String msg);

    static{
        System.loadLibrary("Hello");
    }

    public static void main(String args[])
    {
        Hello h=new Hello();

        h.message("Welcome JNI");
    }
}