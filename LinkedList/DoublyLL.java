public class DoublyLL {
    public class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public Node head;
    public Node tail;
    public static int size;

    // addFirst
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }

    // print
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // removeFirst
    public int removeFirst() {
        if (head == null) {
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;
        }
        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }

    public int removeLast() {
        if (head == null) {
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;
        }
        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }

        Node temp = head;
        Node prev = temp;
        while (temp.next != null) {
            prev = temp; // second last node
            temp = temp.next; // last node
        }

        int val = temp.data;
        prev.next = null;
        size--;
        return val;

    }

    public void reverseDLL() {
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();
        // dll.addFirst(3);
        // dll.addFirst(2);
        // dll.addFirst(1);
        // dll.print();
        // System.out.println("Size: "+dll.size);

        // dll.removeFirst();
        // dll.print();
        // System.out.println("Size: "+dll.size);
        // dll.removeFirst();
        // dll.print();
        // System.out.println("Size: "+dll.size);

        // dll.addLast(1);
        // dll.addLast(2);
        // dll.addLast(3);
        // dll.addLast(4);
        // dll.addLast(5);
        // dll.print();
        // System.out.println("Size: " + dll.size);
        // dll.removeLast();
        // dll.removeLast();
        // dll.print();
        // System.out.println("Size: " + dll.size);

        dll.addLast(1);
        dll.addLast(2);
        dll.addLast(3);
        dll.addLast(4);
        dll.addLast(5);
        dll.print();
        dll.reverseDLL();
        dll.print(); 
    }
}
