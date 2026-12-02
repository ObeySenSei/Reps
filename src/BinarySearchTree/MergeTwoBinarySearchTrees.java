package BinarySearchTree;
import java.util.*;
import java.util.ArrayList;

public class MergeTwoBinarySearchTrees {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }

    public static void inorder(Node root, ArrayList<Integer> list) {      /// Inorder traversal
        if (root == null) return;

        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }

    public static ArrayList<Integer> mergeBSTs(Node root1, Node root2) {   /// Merge two sorted ArrayLists

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();

        // Store the inorder traversals (sorted order of both BSTs)
        inorder(root1, list1);
        inorder(root2, list2);

        int i = 0;
        int j = 0;

        // Compare elements from both lists and add accordingly inside our Arraylist.
        while (i < list1.size() && j < list2.size()) {

            if (list1.get(i) < list2.get(j)) {
                result.add(list1.get(i));
                i++;
            }
            else {
                result.add(list2.get(j));
                j++;
            }
        }

        while (i < list1.size()) {      // Add remaining elements from list1
            result.add(list1.get(i));
            i++;
        }
        while (j < list2.size()) {       // Add remaining elements from list2
            result.add(list2.get(j));
            j++;
        }
        return result;
    }
    public static Node createBalancedBST(ArrayList<Integer> list, int start, int end) {

        if (start > end) {                         // Base case
            return null;
        }

        int mid = (start + end) / 2;               // Find middle element

        Node root = new Node(list.get(mid));  // Create a root node

        root.left = createBalancedBST(list, start, mid - 1);   // Build left subtree
        root.right = createBalancedBST(list, mid + 1, end);    // Build right subtree

        return root;
    }

    public static void main(String[] args) {

        Node root1 = new Node(3);   // First BST
        root1.left = new Node(1);
        root1.right = new Node(5);

        Node root2 = new Node(4);   // Second BST
        root2.left = new Node(2);
        root2.right = new Node(6);

        ArrayList<Integer> result = mergeBSTs(root1, root2);           // Merge both BSTs
        System.out.println("Merged List in Sorted Order: " + result);  // Check if the resultant array is sorted

        Node balancedRoot = createBalancedBST(result, 0, result.size() - 1);

       /*  ArrayList<Integer> check = new ArrayList<>();
           inorder(balancedRoot, check);

           System.out.println("Balanced BST Inorder: " + check);  */
    }
}

/**

 public static void inorder(Node root, ArrayList<Integer> list) {
 if (root == null) return;

 inorder(root.left, list);
 list.add(root.data);
 inorder(root.right, list);

 Let's follow the recursion. BST 1: root = 3

 1. Start at node 3. The method first calls inorder(3.left, list1), so we move to node 1.
 2. At node 1, we first check its left child. It is null, so the recursive call returns.
 3. We are back at node 1. Now execute list.add(root.data). We add 1 to list1.
 4. Next, check the right child of node 1. It is null, so we return to node 3.
 5. Back at node 3, we now execute list.add(root.data). We add 3 to list1.
 6. Now move right to node 5. Its left child is null, so we return, add 5, and check its right child, which is also null.

 */
