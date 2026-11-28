package BinaryTrees;
public  class test {
    static class Node {
        int data;
        Node left, right;
        Node(int data){
            this.data = data;
        }
    }
    public static Node buildTree (int[]nums, int start, int end){
        if(start > end){
            return null;      // Means basically we have finished exploring a particular Node. So propagate your way up the recursion stack
        }

        int mid = start + (end - start) / 2;
        Node root = new Node(nums[mid]);    // Set a current element inside our array as the Mid Value.

        root.left = buildTree(nums, start , mid - 1 );
        root.right = buildTree(nums, mid + 1, end);

        return root;   ///  Returns the current root along with its completed left and right subtrees to the previous recursive call.
    }
    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    public static void main(String[] args) {

        int[] nums = {-10, -3, 0, 5, 9};
        Node root = buildTree(nums, 0, nums.length - 1);
        System.out.println("Inorder Traversal:");
        inorder(root);

    }
}



