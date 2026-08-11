public class swtich {
    static void main(String[] args) {
        int a=2;
        switch(a){
             case 1:
                System.out.println("the number is 1");
                break ;
            case 2:
                System.out.println("the number is 2");
                break ;

            default :
                System.out.println("no number matched");
        }
        String day ="monday";
        switch(day){
            case "monday","tuesday"-> System.out.println("it is a week day ");

            default -> System.out.println("no day matches");



        }

    }



}
