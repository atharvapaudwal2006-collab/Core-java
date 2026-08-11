public class overloading_constructors {
    String name;
    int age;
    String department;
    overloading_constructors(String name){
        this.name=name;
        age=18;
        department="comps";
    }
    overloading_constructors(int age){
        this.age=age;
        name="allen";
        department="ecs";
    }


    static void main(String[] args) {
        overloading_constructors student1=new overloading_constructors("atharva");
        overloading_constructors student2=new overloading_constructors(19);
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student2.name);
        System.out.println(student2.age);
    }

}
