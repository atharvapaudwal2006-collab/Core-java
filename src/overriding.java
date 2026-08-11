class C{
    void show(){
        System.out.println("this shows A");
    }
}
class D extends C{
    @Override
    void show(){
        System.out.println("this is B");
    }
}


public class overriding {
    static void main(String[] args) {
        D b1=new D();
        b1.show();

    }

}
