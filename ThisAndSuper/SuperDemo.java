package ThisAndSuper;

class Parent {
    int a = 10;

    Parent(int n) {
        System.out.println("Parent class constructor called..... " + n);
    }

    int calculate(int n) {
        return n * n;
    }
}

public class SuperDemo {

    static class Example extends Parent {

        int n;

        Example(int n) {
            super(n);

            System.out.println("Parent class method called..... "
                    + super.calculate(n));

            this.n = n;

            System.out.println("This is current class variable: " + this.n);
            System.out.println("This is parent class variable: " + super.a);
        }
    }

    public static void main(String[] args) {
        Example e1 = new Example(5);
    }
}