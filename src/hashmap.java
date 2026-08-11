import java.util.HashMap;

public class hashmap {
    static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        map.put("apple",50);
        map.put("mango",70);
        map.put("orange",30);

//        map.remove("orange");
        System.out.println(map.get("apple"));
        System.out.println(map.containsKey("orange"));
        System.out.println(map.containsValue(70));
        System.out.println(map.size());
        for(String key:map.keySet()){
            System.out.println(key+" price: "+map.get(key));
        }



    }
}
