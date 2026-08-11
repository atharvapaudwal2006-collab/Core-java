abstract class Shape{
    abstract double area();

    void display(){
        System.out.println("hello bhai");
    }
}
class Circle extends Shape{
    double r;
    Circle(double r){
        this.r=r;
    }

    @Override
    double area(){
        return Math.PI*r*r;
    }

}




public class abstraction {
    static void main(String[] args) {
 Circle c=new Circle(3.142);
        System.out.println(c.area());
    }
}
