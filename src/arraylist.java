import java.util.ArrayList;
import java.util.Collections;
import java.util.*;

public class arraylist {
    static void main(String[] args) {
        ArrayList<String> a=new ArrayList<>();
        a.add("atharva");
        a.add("allen");
        a.add("pranav");
        a.set(1,"shrushti");
        a.remove(2);
        System.out.println(a.size());
        System.out.println(a.get(0));
        System.out.println(a.isEmpty());
        System.out.println(a.contains("atharva"));
        Collections.sort(a);
        System.out.println(a);
//        Scanner sc=new Scanner(System.in);
//        ArrayList<String> names=new ArrayList<>();
//        System.out.println("enter the number of friends");
//        int numof=sc.nextInt();
//        sc.nextLine();
//        for(int i=1;i<=numof;i++){
//            System.out.println("enter their name : ");
//            String name=sc.nextLine();
//            names.add(name);
//        }
//        System.out.println(names);
//
//        sc.close();


    }
}
