package BinarySearchTree;

public class SortedArrayToBST {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
        }
    }

    public static Node buildTree(int[] nums, int start, int end) {

        if (start > end) {   /// Base case: If current array range is empty, so there is no node to create for this particular child.
            return null;
        }

        int mid = start + (end - start) / 2;    // Find middle element
        Node root = new Node(nums[mid]);   // Create root node

        root.left = buildTree(nums, start, mid - 1);       // Build left subtree
        root.right = buildTree(nums, mid + 1, end);       // Build right subtree

        return root;   ///  Returns the current root along with its completed left and right subtrees to the previous recursive call.
    }

    // Print tree using inorder traversal
    public static void inorder(Node root) {

        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }


    public static void main(String[] args) {
        int[] nums = {-10, -3, 0, 5, 9};

        Node root = buildTree(nums, 0, nums.length - 1);

        System.out.println("Inorder Traversal:");
        inorder(root);
    }
}
/**

 if (start > end) {
 return null;

 It means the current array range is empty, so there is no node to create for this particular child.

 What happens next?
 1. The current recursive call returns null.
 2. Control goes back to its parent recursive call.
 3. The parent assigns null to the corresponding left or right child.
 4. The parent continues executing its remaining statements.

 return null → This particular branch has no more nodes. Go back to the parent.
 return root → This subtree is complete. Return its root to the parent.

 So we 're propagating our way back up the recursion stack, but only after completing each particular branch.


 */
