public class arrays2d {
    static void main(String[] args) {
        String[][] groceries={
                {"tomato","potato","radish"},
                {"chicken","mutton","eggs"}
                                           };
        for(String[] g:groceries){
            for (String m:g){
                System.out.println(m);
            }


        }
    }
}
