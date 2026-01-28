package ArrayList;

import java.util.*;
public class SampleArrayList {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        //add element -> O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

        //Get element -> O(1)
        System.out.println(list.get(2));

        //Delete element -> O(n)
        list.remove(2);
        System.out.println(list);

        //Set element at index -> O(n)
        list.set(2,100);
        System.out.println(list);

        //Contains element -> O(n)
        System.out.println(list.contains(2));
    }
}
