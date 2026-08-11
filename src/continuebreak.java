public class continuebreak {
    static void main(String[] args) {
        for(int i=0;i<11;i++){
            if(i==5){
                continue;
            }
            else if(i==9){ break;}
            System.out.println(i);
        }
    }
}
