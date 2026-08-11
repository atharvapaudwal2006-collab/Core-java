class Car{
    String model;
    int year ;
    Engine engine;
    Car(String model,int year,String enginetype){
       this.model=model;
       this.year=year;
       this.engine=new Engine(enginetype);
    }
    void start(){
       this.engine.start();
        System.out.println("the car is started");
    }
}
class Engine{
    String type;
    Engine(String type){
        this.type=type;

    }
    void start(){
        System.out.println("starting the v12");
    }
}

public class composition {
    static void main(String[] args) {
     Car c1=new Car("BMW",2025,"V12");
        System.out.println(c1.model);
        System.out.println(c1.engine.type);
        c1.start();
    }
}
