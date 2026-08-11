public class searcharray {
    static void main(String[] args) {
int target=13;
int[] num= {1,2,3,4,5,12};
boolean isthere=false;

for (int i=0;i<num.length;i++){
    if(num[i]==target){
        System.out.println("contains the number");
        isthere=true;
        break;
    }

    }
        if(!isthere){
            System.out.println("number not there");

}




    }




}
