package Polymorphism;

public class MethodOverloading {

        int calculate(int a,int b){
            return a+b;

        }
        int calculate(int a,int b,int c){
            return a+b+c;
        }
        float calculate(float a,float b){
            return a+b;
        }

        public static void main(String[] args) {
            MethodOverloading m=new MethodOverloading();
            System.out.println("addition of 2 int:"+m.calculate(50,10));
            System.out.println("addition of 3 int:"+m.calculate(50,10,10));
            System.out.println("addition of 2 float:"+m.calculate(50.2f,10.8f));


        }
    }

