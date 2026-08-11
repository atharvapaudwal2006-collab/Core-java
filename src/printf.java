public class printf {
    static void main(String[] args) {

        int a=12;
        String s="atharva";
        double d=12.99;
        char c='a';
        boolean b=true;
        System.out.printf("my name is %s and start with %c it is %b that im a student i have to pay %.2f and %d \n",s,c,b,d,a);
       // %.2f is to give value till second decimal
        double l=100000;
        int num=-11;
        System.out.printf("%(d \n",num); // if negative then it will be in brackets
        System.out.printf("% d \n",num); // if negative then it will show negative or space will be there if positive

        System.out.printf("%,f\n",l); // , means giving proper thousands place to  l
        int num1=24;
        System.out.printf("%4d",num1); // 04 means 0 padding 4 times , 4 means number shift to right 4 places,-4 for left



    }
}
