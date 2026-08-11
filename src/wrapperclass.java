public class wrapperclass {
    public static void main(String[] args) {
        //autoboxing
        Integer i = new Integer(24);
        Double d = new Double(3.14);
        Character c = new Character('A');
        Boolean b = new Boolean(true);
        //unboxing
        int x = i;
        double y = d;// and so on
        String l = i.toString() +" "+ d.toString();
        System.out.println(l);
        int m=Integer.parseInt("24");//string to integer
        double n=Double.parseDouble("3.14");//string to double
        boolean bl=Boolean.parseBoolean("true");//string to boolean
        char ch='a';
        System.out.println(Character.isLetter(ch));
        System.out.println(Character.isUpperCase(ch));

    }
}
