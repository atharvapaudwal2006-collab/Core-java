public class arrayofobjects {
    String model, color;

    arrayofobjects(String model,String color){
        this.model=model;
        this.color=color;
    }
    void drive(){
        System.out.println("your are driving a "+this.model+" "+this.color);
    }

    static void main(String[] args) {
        arrayofobjects[] cars={new arrayofobjects("venue","green"),
                new arrayofobjects("bmw","black")
        };
        for(arrayofobjects i:cars){
            i.drive();
        }
    }







}
