package constructor;

public class Demo {
    public Demo()
    {
        System.out.println("Hello World");
    }

    public Demo(int a,int b)
    {
        int c=a+b;
        System.out.println("Addition="+c);
    }
    public static void main(String[]args)
    {
        Demo d=new Demo();
        Demo d1=new Demo(1,2);
    }
}
