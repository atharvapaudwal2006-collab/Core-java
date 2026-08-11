abstract class animals{
   abstract void eat();
    void breed(){
        System.out.println("animals breed ");
    }
}
class snake extends animals{
    @Override
    void eat(){
        System.out.println("eats chicken");
    }
}
class lizzard extends animals{
    @Override
    void eat() {
        System.out.println("eat fish");
    }
}


public class runtimepoly {
    static void main(String[] args) {
        animals a=new snake();
        a.eat();
        animals b=new lizzard ();
        b.eat();
    }
}
