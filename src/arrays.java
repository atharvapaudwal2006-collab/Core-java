import java.util.*;
public class arrays {
    public static void main(String[] args){
    int[] nums={1,2,3,4,5,12,6};
        System.out.println(nums[2]);
//        System.out.println(nums.length);
//        Arrays.sort(nums);
//        for(int num:nums)
//            System.out.print(num);
//
//        Arrays.fill(nums,69);
//        for(int num:nums){
//          System.out.println(num);}
   Scanner s=new Scanner(System.in);
//        System.out.println("enter first index element");
//        nums[0] =s.nextInt();
        System.out.println(nums[0]);
        int[] n=new int[5];
      for(int i=0;i<n.length;i++){
          System.out.printf("enter the element %d",i+1);
              n[i]=s.nextInt();
      }
      for(int n1:n){
          System.out.println(n1);
      }


}

}
