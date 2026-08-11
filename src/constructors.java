
public class constructors {
    String name;
    int id;
    char div;
    int std;
    constructors(String name,int id,char div,int std){
        this.name=name;
        this.id=id;
        this.div=div;
        this.std=std;
    }

    static void main(String[] args) {
        constructors student1=new constructors("atharva",24,'B',12);
        constructors student2=new constructors("allen",21,'B',12);
        System.out.println(student1.name);
        System.out.println(student1.id);
        System.out.println(student2.name);
        System.out.println(student2.id);

    }
}
