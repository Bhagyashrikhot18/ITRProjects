package Polymorphism;

public class Area {
    float r = 2.5f;
    float d;

    void findDimeter() {
        d = 2 * r;
        System.out.println("Diameter="+d);
    }

    void findArea() {
        double PI = 3.14;
        double area = PI * r * r;
        System.out.println("Area of Circle=" + area);
    }

    public static void main(String[] args) {
        Area a = new Area();
        a.findDimeter();
        a.findArea();
    }
}
