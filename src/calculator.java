import java.util.*;


public class calculator {
    static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter first number:");
        int a=s.nextInt();
        System.out.println("enter second number:");
        int b=s.nextInt();
        System.out.println("enter your operation *,/,%,+,-");
        String operation=s.nextLine();
        switch(operation){
            case "*" -> System.out.println(a*b);
            case "+" -> System.out.println(a+b);
            default -> System.out.println("operation not valid");





        }


    s.close();
    }
}
