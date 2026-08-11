import java.util.Scanner;


public class javabasics {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a number");
        int a=s.nextInt();
        System.out.println("enter your name ");
        String b = s.next();
        System.out.println("your name :"+b);
        System.out.println("your number is :" +a);
        int age = 12;
        double pay = 12.99;
        char c = 'a';
        String d=s.nextLine();
        double e=s.nextDouble();

//        boolean b=true;

        System.out.print("hello");
    }
}