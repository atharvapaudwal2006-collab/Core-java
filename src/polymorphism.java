import java.lang.classfile.Interfaces;


class animal{
    void sound(){
        System.out.println("animals makes sound");
    }
}
class fish extends animal{
    @Override
    public void sound(){
        System.out.println("fish does not make sound");
    }
}
class Dog extends animal{
    @Override
   public void sound(){
        System.out.println("the dog barks");
    }
}

public class polymorphism {
    static void main(String[] args) {
        Dog dog=new Dog();
        fish fishs=new fish();
    animal[] janwar={dog, fishs};
    for(animal animals: janwar){
        animals.sound();
    }
    }


}
