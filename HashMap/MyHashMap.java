import java.util.*;

public class MyHashMap {
    public static void main(String[] args) {
        // Create
        HashMap<String, Integer> hm = new HashMap<>();

        // Insert
        hm.put("phys",90);
        hm.put("maths",94);
        hm.put("eng",86); 
        hm.put("hindi",92); 
        // hm.put("phys",99);
        System.out.println(hm);

        // System.out.println(hm.get("maths"));
        // System.out.println(hm.containsKey("eng"));

        // hm.remove("eng");
        // System.out.println(hm);

        //iteration on HashMap
        Set<String> keys = hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("Key: "+k+", Value: "+hm.get(k));
        }
    }
}