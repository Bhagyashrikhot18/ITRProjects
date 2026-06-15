package Exception;

public class PropagationDemo {
   void m()throws Exception{
       int i=10/0;
       System.out.println(i);
   }
   void n()throws Exception{
       m();
   }
   void o() throws Exception{
       n();
   }

    public static void main(String[] args) throws Exception {
        PropagationDemo d=new PropagationDemo();
        d.o();
    }
}
