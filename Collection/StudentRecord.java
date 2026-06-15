package Collection;
import java.util.*;
public class StudentRecord {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(101);
        al.add(102);
        al.add(103);
        al.add(104);
        al.add(null);
        System.out.println(al);
for(Integer i:al)
{
    System.out.println(i);
}
    }
}
