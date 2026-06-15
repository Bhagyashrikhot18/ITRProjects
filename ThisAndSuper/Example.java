package ThisAndSuper;

class ParentNew
{

    double PI=3.14;
    double d,area,r;
    ParentNew()
    {
     d=2*r;
        System.out.println("Diameter="+d);
    }

    }
public class Example extends ParentNew{
    Example(double r){
        super();
        this.r=r;
        area=PI*r*r;
        System.out.println("Area="+area);
}
    public static void main(String[] args) {
        Example p=new Example(2.5);
    }
}
