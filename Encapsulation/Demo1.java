package Encapsulation;

class Parent {
    private String name;
    private String username;
    private String string;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getString() {
        return string;
    }

    public void setString(String string) {
       this.string = string;
    }
}
public class Demo1 extends Parent{

    Demo1()
    {
        super.setName("Code Crafters");
        super.setUsername("Code Crafters");
        super.setString("1234");
        this.show();
    }
    void show(){
        System.out.println("Name:"+super.getName());
        System.out.println("Username:"+super.getUsername());
        System.out.println("Password:"+super.getString());
    }

    public static void main(String[] args) {
        Demo1 demo=new Demo1();
    }
}
