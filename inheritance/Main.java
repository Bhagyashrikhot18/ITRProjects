package inheritance;
    class SP {
        int m,n;
        void getN(int a, int b) {

            m=a;
            n=b;

            System.out.println("a=" + m);
            System.out.println("b=" + n);
        }
    }
        class Parent extends SP
        {
            void addition()
            {
                int add =m+n;
                System.out.println("addition="+add);
            }
        }
       public class Main extends Parent
        {
            public static void main(String[] args) {
                Main c = new Main();
                c.getN(5, 9);
                c.addition();
            }
        }


