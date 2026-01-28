public class BinaryTreeDiameter {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static int height(Node root) {
            if (root == null) {
                return 0;
            }

            int lh = height(root.left);
            int rh = height(root.right);
            return Math.max(lh, rh) + 1;
        }
        /*
         * // O(n^2) time complexity
         * 
         * // public static int diameter(Node root) {
         * // if (root == null) {
         * // return 0;
         * // }
         * 
         * // int leftDiam = diameter(root.left);
         * // int leftHt = height(root.left);
         * // int rightDiam = diameter(root.right);
         * // int rightHt = height(root.right);
         * 
         * // int selfDiam = leftHt + rightHt + 1;
         * 
         * // return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
         * // }
         */

        static class Info {
            int ht;
            int diam;

            public Info(int ht, int diam) {
                this.diam = diam;
                this.ht = ht;
            }
        }

        public static Info diameter(Node root) {
            if (root == null) {
                return new Info(0, 0);
            }

            Info leftInfo = diameter(root.left);
            Info rightInfo = diameter(root.right);

            int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

            int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);

            return new Info(ht, diam);
        }
    }

    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, 9, -1, -1, -1, 5, -1, 6, -1, 7, -1, -1, 3, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Height of tree = " + tree.height(root));
        // System.out.println("Diameter of tree = " + tree.diameter(root));
        System.out.println("Diameter of tree = " + tree.diameter(root).diam);
    }
}
