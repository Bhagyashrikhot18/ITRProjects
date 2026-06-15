package Exception;

public class ArrayDemo {
    public static void main(String[] args) {
        try{
            int a[]={1,2,3,4,5,6};
            System.out.println("Print Array:"+a[8]);
            for(int i:a){
                System.out.println(i);
            }
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }
    }
}
