package Exception;

public class ArithmeticExce {
    public static void main(String[] args) {

        try {
            int a = 1 / 0;
            System.out.println("answer="+a);
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
    }
}