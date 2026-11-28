package BinaryTrees;

public  class test {
    static class Node {
        int val;
        Node left, right, next;

        Node( int val) {
            this.val = val;
        }
    }
    private static Node findLCA(Node root, Node p, Node q) {
        if(root == null) return null;

        if(p.val < root.val && q.val < root.val){
            return findLCA(root.left,p,q);
        }
        if(p.val > root.val && q.val > root.val){
            return findLCA(root.right,p,q);
        }
        return root; // Basically p and q lies in either sides of the current root or the current root itself is on of the targets. i.e p/q.
    }


    public static void main(String[] args) {

/*                 6
                /    \
               2       8
              / \     / \
             0   4   7   9
                / \
               3   5

       p = 2, q = 4     LCA = 2  */

        Node root = new Node(6);
        root.left = new Node(2);
        root.right = new Node(8);

        root.left.left = new Node(0);
        root.left.right = new Node(4);
        root.left.right.left = new Node(3);
        root.left.right.right = new Node(5);

        root.right.left = new Node(7);
        root.right.right = new Node(9);

        Node p = root.left.right.left;
        System.out.println(p.val);
        Node q = root.left.right.right;
        System.out.println(q.val);

        Node ans = findLCA(root, p, q);
        System.out.println(ans.val);
    }

}




