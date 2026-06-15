package inheritance;

class DemoParent
{
    void demoP()
    {
        System.out.println("parent class method called..");
    }
}
class DemoChild1 extends DemoParent
{
    void show()
    {
        System.out.println("Child1 method called...");
    }
}
 class DemoChild2 extends DemoParent
{
    void display()
    {
        System.out.println("Child2 method called...");
    }

}
public class Demo
{
    public static void main(String[] args) {


        DemoChild1 c1 = new DemoChild1();
        c1.demoP();
        c1.show();
        DemoChild2 c2=new DemoChild2();
        c2.display();
        c2.demoP();
    }
}
