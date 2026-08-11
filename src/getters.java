import java.util.Scanner;
class stud{
    private String name;
    private int id;
    private char div;
    String Getname(){
        return this.name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    void Setname(String name){
       this.name=name;
    }
}



public class getters {
    static void main(String[] args) {
        stud s1=new stud();
        s1.setId(4);
        s1.Setname("atharva");
        System.out.println(s1.getId());
        System.out.println(s1.Getname());

    }
}
