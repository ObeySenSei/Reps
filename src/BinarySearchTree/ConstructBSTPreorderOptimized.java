package BinarySearchTree;

public class ConstructBSTPreorderOptimized {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }

    public static Node helper(int[] preorder, int[] idx, int bound) {

        // Base condition and Check whether the current element is Valid
        if (idx[0] == preorder.length || preorder[idx[0]] > bound) {        /// idx[0] is checked using its current value, not original value
            return null;
        }
        // if ( 3 >= 6 || 7 > 10 )  Both statements returns False and the if loop is skipped. 7 > 10 is because the question says that only unique elements exists in the BST.
        // We use >= because once the index reaches the array length, all elements have been processed.
        // The index is now outside the valid range. So stop this recursive call and return null

        Node root = new Node(preorder[idx[0]]);          /// Create its node and increment the index
        idx[0]++;                                             /// Only after creating the node do we increment the index !!


        root.left = helper(preorder, idx, root.data);   /// Construct the left subtree. Its values cannot exceed the current root's value.
        root.right = helper(preorder, idx, bound);            /// Construct the right subtree. It inherits the upper bound value of its parent.

        return root;
    }

    public static Node bstFromPreorder(int[] preorder) {
        int[] idx = {0};       // This creates an array containing one value. Every time we execute idx[0]++, the value changes 0,1,2,3,4...
        return helper(preorder, idx, Integer.MAX_VALUE);
    }
    //  We are passing our int[] index array as an argument to the helper() method.  Index[0] - our current position in the preorder array
    // index	Tracks our current position , Integer.MAX_VALUE	Initial upper boundary

    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

/*                 8
                 /   \
                5     10
               / \      \
              1   7      12      */

        int[] preorderArray = {8, 5, 1, 7, 10, 12};

        Node root = bstFromPreorder(preorderArray);

        System.out.print("Inorder Traversal: ");
        inorder(root);

    }
}
/**

 idx[0] >= preorder.length	  No elements left
 preorder[idx[0]] > bound	  Current element exceeds the permitted upper bound

 We return null if we have exhausted the preorder array or if the current element exceeds the permitted upper bound of the current subtree.
 In the second case, we don't increment the index because the same element may belong to another subtree.

 preorder = {8, 5, 1, 9, 10, 12}  Suppose we are constructing the left subtree of 8.
 Our bound is:        bound = 8          The next element is 9.
 Check: 9 > 8 → TRUE                     Therefore: return null;
 We backtrack because 9 cannot belong to the left subtree of 8.


 "We don't increment the index because the same element may belong to another subtree"
 It means we haven't used that element yet. It simply doesn't belong to the current subtree, but it might belong to another subtree.

 Input: {8, 5, 1, 9, 10, 12}

 Suppose we are constructing the left subtree of 8. Now the next element is 9.
 Our current bound is 1 (we are checking the left subtree of node 1).
 preorder[idx[0]] > bound ... 9 > 1 → TRUE ... return null;

 Now, why don't we increment idx[0]?
 Because 9 is not invalid for the entire BST. It's only invalid for the current position.

 The key distinction
 - return null = Reject the current position.
 - idx[0]++ = Consume the current element.
 We only increment the index when we successfully create a node.


 Why pass index as an array?
 This is the important part.
 Java passes arguments by value. However, when we pass an array, the copied value is its reference to the same array object.
 Therefore, when we do: index[0]++;
 We modify the same array that every recursive helper call accesses.

 We pass the index as an integer array so that all recursive calls can share and modify the same traversal position.
 This allows us to process the preorder array sequentially without manually returning an updated index from every recursive call.


 If we had simply passed an ordinary int index = 0, each recursive call would receive its own copy of the integer.
 Updating it wouldn't update the caller's variable.


 */