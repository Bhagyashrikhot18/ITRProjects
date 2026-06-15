package ThisAndSuper;

public class ThisDemo {
    String name;
    int age;

    ThisDemo(String n,int a){
        this.name=n;
        this.age=a;
    }

    void show(){
        System.out.println("name:"+this.name+":"+this.age);
    }

    public static void main(String[] args) {
        ThisDemo d=new ThisDemo("Code Crafters",5);
        d.show();
    }
}
