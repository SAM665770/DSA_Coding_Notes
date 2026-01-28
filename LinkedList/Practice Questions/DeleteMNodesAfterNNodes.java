public class DeleteMNodesAfterNNodes {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public static int size;

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void print() {
        if (head == null) {
            System.out.println("Linked list is empty");
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void deleteMNodes(int m, int n, Node head) {
        Node prev = head;
        Node end = head;
        Node beforeEnd = head;
        while (m - 1 != 0) {
            prev = prev.next;
            m--;
        }

        int itr = m + n;
        while (itr != 0) {
            beforeEnd = end;
            end = end.next;
            itr--;
        }

        beforeEnd.next = null;
        prev.next = end;

    }

    // Function to skip m nodes and then delete n nodes
    // of the linked list
    static Node skipMdeleteN(Node head, int m, int n) {
        Node curr = head; // Current node pointer
        Node t; // Temporary node pointer
        int count; // Counter variable

        // Traverse through the entire linked list
        while (curr != null) {

            // Skip m nodes
            for (count = 1; count < m && curr != null; count++)
                curr = curr.next;

            // If end of the list is reached, return the
            // head
            if (curr == null)
                return head;

            // Start from the next node and delete n nodes
            t = curr.next;
            for (count = 1; count <= n && t != null; count++) {
                Node temp = t;
                t = t.next;

                // Dereference the node for garbage
                // collection
                temp = null;
            }

            // Link the current node to the remaining list
            curr.next = t;

            // Move the current pointer to the next node
            curr = t;
        }

        return head;
    }

    public static void main(String args[]) {
        DeleteMNodesAfterNNodes ll = new DeleteMNodesAfterNNodes();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        ll.addLast(7);
        ll.addLast(8);
        ll.print();

        ll.skipMdeleteN(ll.head, 2, 2);
        ll.print();
    }
}