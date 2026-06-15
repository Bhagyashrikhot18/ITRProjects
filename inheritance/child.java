package inheritance;

class Parent1 {
    public int addition(int a, int b) {
        return a + b;
    }
}

public class child extends Parent1 {
    public static void main(String[] args) {
        child c = new child();
        System.out.println("Addition="+c.addition(5, 5));
    }

}
