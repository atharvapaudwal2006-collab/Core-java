public class strings {
    static void main(String[] args) {
       String s= "atharva";
//        System.out.println(s.length());
//        System.out.println(s.charAt(0));
//        System.out.println(s.indexOf("h"));
        System.out.println(s.lastIndexOf("a"));
//        System.out.println(s.toUpperCase());
//        System.out.println(s.toLowerCase());
//        System.out.println(s.trim()); // to trim extra spaces
        System.out.println(s.replace("a","s"));
//        System.out.println(s.substring(2));
        System.out.println(s.substring(2,5));
//        if(s.isEmpty()){
//            System.out.println("string is empty ");
//        }
//        else{
//            System.out.println("string is not empty ");
//        }
//        if(s.contains("a")){
//            System.out.println("string contains a ");
//        }
//        else{
//            System.out.println("string does not contain a");
//        }
//        if(s.equals("atharva") ) System.out.println("this is your name ");
        System.out.println(s.startsWith("a"));
        System.out.println(s.endsWith("rva"));
        System.out.println(s.lastIndexOf("a",5));
        //5 mtlb udr tk in string search krega uske badme nhi
        System.out.println(s.indexOf("a",2));


    }
}
