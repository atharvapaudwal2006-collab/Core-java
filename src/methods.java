public class methods {
     void meth(int age,String name){
        System.out.printf("hello %s how are you %d?\n",name,age);
    }
     int square(int num){
         return num*num;
     }
     String fullname(String firstname,String lastname){
         return  firstname+" "+lastname;
     }
     boolean lie(String firstname){
         return firstname=="atharva";
     }
    public static void main(String[] args){
         methods m=new methods();
        m.meth(18,"athu");
        m.meth(17,"allen");
        m.meth(16,"milind");
        System.out.println(m.square(3));
        System.out.println(m.fullname("atharva","paudwal"));
        System.out.println(m.lie( "atharva"));



    }

}
