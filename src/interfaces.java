
interface form{
    String name(String name);
    int id(int id);
    String email(String email);
}
interface fee{
    int feereceipt(int amount);
}
class schoolform implements form,fee{
    @Override
   public String name(String name){
       return name;
    }
    @Override
    public int id(int id){
        return id;
    }
    @Override
    public String email(String email){
        return email;
    }
    @Override
    public int feereceipt(int amount){
        return amount;
    }

}
// multiple inheritance can be possible with interface

public class interfaces {
    static void main() {
        schoolform f1=new schoolform();
        System.out.println(f1.name("atharva"));
        System.out.println(f1.id(15));
        System.out.println(f1.email("atharvapaudwal"));
        System.out.println(f1.feereceipt(120000));

    }
}
