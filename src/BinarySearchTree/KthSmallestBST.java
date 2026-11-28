package BinarySearchTree;

public class KthSmallestBST {
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;
        TreeNode(int data) {
            this.data = data;
        }
    }
    static int track = 0;
    public static int KthSmallest(TreeNode root, int k){
        if(root == null) return -1;

        if(root.left != null){
            int leftAns = KthSmallest(root.left,k);
            if(leftAns != -1){        /// Basically means if we have found the Kth Element on the left subtree. The other nodes are returning -1 when they don't find k in their Nodes.
                return leftAns;
            }
        }
        if (track + 1 == k){         /// Basically means we have found the ans at the Root level.
            return root.data;
        }
        track = track + 1;           /// I've to increment my track to remember how many nodes have been visited so far.

        if(root.right != null){
            int rightAns = KthSmallest(root.right,k);
            if(rightAns != -1){        /// Basically means if we have found the Kth Element on the left subtree.
                return rightAns;
            }
        }
        return -1;
    }
    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);


        System.out.println(KthSmallest(root,4));
        /* After the first query, track retains its previous value. It doesn't automatically return to zero because it's a static variable.
        So after resetting it, we can track multiple queries of the same BST */
        track = 0;
        System.out.println(KthSmallest(root, 2));
    }
}
/*

if (leftAns != -1) {
    return leftAns;
This is important because once the answer is found, every parent propagates that answer upwards without continuing its traversal.


What happens after finding 4?
This is the important recursion concept:
1. Node 4 returns 4 to node 3.
2. Node 3 receives leftAns = 4.
3. Since leftAns != -1, node 3 immediately returns 4.
4. The answer keeps propagating upwards until the original function call receives it.
No further traversal happens after the answer is found.

 */