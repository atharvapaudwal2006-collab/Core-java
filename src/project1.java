import java.util.Scanner;
public class project1 {
    static void main(String[] args) {
        Scanner s =new Scanner(System.in);
//        System.out.println("enter the adjective");
//        String adj=s.nextLine();
//        System.out.println("enter the name");
//        String name =s.nextLine();
//        System.out.println("there was a "+adj+" (adjective) which had a name"+name);
        System.out.println("enter the order");
        String food= s.next();
        System.out.println("what is the cost");
        double d=s.nextDouble();
        System.out.println("how much is the quntity");
        int q=s.nextInt();
        double dd=q*d;
        System.out.println("your total is "+dd);
    }
}
