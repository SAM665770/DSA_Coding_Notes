package ArrayList.PracticeQuestions;

import java.util.*;

public class MonotonicArrayList {
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        // list.add(1);
        // list.add(2);
        // list.add(2);
        // list.add(3);
        // System.out.println(isMonotonic(list));

        // list.add(6);
        // list.add(5);
        // list.add(4);
        // list.add(4);
        // System.out.println(isMonotonic(list));

        list.add(1);
        list.add(3);
        list.add(2);
        System.out.println(isMonotonic(list));

    }

    public static boolean isMonotonic(ArrayList<Integer> list) {
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        if (list.equals(sortedList)) {
            return true;
        }

        Collections.sort(sortedList, Collections.reverseOrder());
        if (list.equals(sortedList)) {
            return true;
        } else {
            return false;
        }

    }
}
