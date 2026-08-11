class genric <Datatype>{
    Datatype variable;
    public void setVariable(Datatype variable)
    {
        this.variable=variable;
    }

    public Datatype getVariable() {
        return this.variable;
    }
}
class Product <Datatype1,Datatype2>{
    Datatype1 item;
    Datatype2 price;
    Product(Datatype1 item,Datatype2 price){
        this.item=item;
        this.price=price;
    }
    public Datatype1 getItem(){
        return this.item;
    }
    public Datatype2 getPrice(){
        return this.price;
    }
}



public class GENERIC {
    static void main(String[] args) {
        genric<String> gen=new genric<>();
        gen.setVariable("atharva");
        System.out.println(gen.getVariable());
        Product<String,Integer> p1=new Product<>("apple",50);
        System.out.println(p1.getItem());
        System.out.println(p1.getPrice());
    }

}
