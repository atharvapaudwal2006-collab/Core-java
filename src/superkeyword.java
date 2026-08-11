class A{
    String name="atharva";
    A(){
        System.out.println("constructor A");
    }
    void display(){
        System.out.println("the name is : "+name);
    }
}
class B extends A{
    String name ="allen";
    B(){
        super();
        System.out.println("constructor B");
    }
    @Override
    void display(){
        System.out.println("this is class b with name of a "+super.name);
        System.out.println("the name is : "+name);
    }
    void show(){
        super.display();
    }

}
public class superkeyword {
    static void main(String[] args) {
        B b1=new B();
        b1.show();
        b1.display();
    }
}
