public class variablescope {
    static int x=5; // class/global variable
    static void main(String[] args) {
        int x=1; // local variable
        System.out.println(x); //1
        doing(); //2
        // java likes to use local variable first

    }
    static void doing(){
        int x=2; //local variable for this function
        System.out.println(x);
    }
}
