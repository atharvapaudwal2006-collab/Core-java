public class errorhandling {
    static void main(String[] args) {
        try{
            System.out.println(1/0);
        }
        catch(ArithmeticException e){
            System.out.println("math went wrong");
        }
        catch(Exception e){
            System.out.println("oops! something went wrong"+e);
        }
        finally {
            System.out.println("this line of code with excute no matter what ");
        }
    }
}
