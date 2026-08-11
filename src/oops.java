public class oops {
      int empid=5;
      int salary=12000;
      String name="atharva";
      boolean isemployee=true;
      void iskicked(){
          System.out.println("the employe is removed");
          isemployee=false;
      }
      void ishiered(){
          System.out.println("the guy is hired");
          isemployee=true;
      }

    static void main(String[] args) {
        oops employee=new oops();
//       System.out.println(employee.name);
       System.out.println(employee.isemployee);
       employee.iskicked();
        System.out.println(employee.isemployee);

    }











}
