class Student{
    String name;
    int age;
    int std;
    Student(String name,int age,int std){
        this.name=name;
        this.age=age;
        this.std=std;
    }
    @Override
    public String toString(){
        return this.name+" "+this.age+" "+this.std;
    }

}

public class tostring {
    static void main(String[] args) {
        // when the s1 is printed it will show direct detials rather than the code
        Student s1=new Student("atharva",18,12);
        System.out.println(s1);

    }
}
