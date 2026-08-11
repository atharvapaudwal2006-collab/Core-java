class grandfather{
    boolean isYoung=false;
    void eat(){
        System.out.println("can eat");
    }
    void walk(){
        System.out.println("can walk");
    }
}
class father extends grandfather{
    void jog(){
        System.out.println("can do jogging");
    }

}
class child extends father{
     void run(){
         System.out.println("can run");
     }

}
public class inheritance {
    static void main(String[] args) {
        child c1=new child();
        System.out.println(c1.isYoung);
    }

}
