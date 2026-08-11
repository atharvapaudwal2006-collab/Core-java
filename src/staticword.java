public class staticword {
    String name;
    int age;
    static int noOfFriends;
    staticword(String name,int age){
        this.name=name;
        this.age=age;
        noOfFriends++;
    }
    static void count(){
        System.out.println("the number of friends are"+noOfFriends);
    }

    static void main(String[] args) {
        staticword friend1= new staticword("atharva",18);
        staticword friend2= new staticword("allen",19);
        System.out.println(staticword.noOfFriends);
        staticword.count();
    }


}
