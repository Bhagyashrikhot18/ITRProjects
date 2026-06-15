package Collection;

import java.util.ArrayList;

public class StudentDemo {
    int id;
    String name;
    StudentDemo(int id,String name)
    { this.id=id;
        this.name=name;
    }

    public static void main(String[] args) {

        StudentDemo d3=new StudentDemo(101,"siya");
        StudentDemo d=new StudentDemo(101,"siya");
        StudentDemo d1=new StudentDemo(102,"riya");
        StudentDemo d2=new StudentDemo(103,"maya");
        StudentDemo d4=new StudentDemo(102,null);
        ArrayList<StudentDemo> al=new ArrayList<>();
        al.add(d);
        al.add(d1);
        al.add(d2);
        al.add(d3);
        al.add(d4);
        al.remove(2);
        for(StudentDemo m:al){
            System.out.println(m.id+","+m.name);

        }

    }
}
