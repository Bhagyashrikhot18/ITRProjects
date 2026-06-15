package string;

import java.sql.SQLOutput;

public class Demo3 {
    public static void main(String[] args)
    {
        String s1="Java";
        String s2="java";
        System.out.println(s1.equals(s2));
        String s3="Hello World";
        System.out.println(s3.contains("Hello"));
        System.out.println(s1.equalsIgnoreCase(s2));
        String Demo="Hello World";
        System.out.println("after replacing="+Demo.replace('e','a'));
        System.out.println("after replacing string="+Demo.replace("Hello","code"));
    }
}
