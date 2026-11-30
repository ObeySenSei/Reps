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

        // Store inorder traversal of both BSTs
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

    public static void main(String[] args) {

        Node root1 = new Node(3);   // First BST
        root1.left = new Node(1);
        root1.right = new Node(5);

        Node root2 = new Node(4);   // Second BST
        root2.left = new Node(2);
        root2.right = new Node(6);

        ArrayList<Integer> result = mergeBSTs(root1, root2);   // Merge both BSTs
        System.out.println("Merged BST: " + result);
    }
}
