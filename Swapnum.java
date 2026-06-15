public class Swapnum
{
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println("Before swapping:");
        {
            System.out.println("a="+a);
            System.out.println("b"+b);
        }
        System.out.println("After Swapping:");
        {
            int temp=a;
            a=b;
            b=temp;
            System.out.println("a="+a);
            System.out.println("b="+b);
        }
    }
}
