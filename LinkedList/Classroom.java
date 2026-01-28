import java.util.LinkedList; // Java Collection Framework

public class Classroom {
    public static void main(String [] args){
        // create
        LinkedList<Integer> ll = new LinkedList<>();

        // add
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addFirst(0);
        // 0->1->2
        System.out.println(ll);
        
        // remove
        // ll.remove(2);
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
}
