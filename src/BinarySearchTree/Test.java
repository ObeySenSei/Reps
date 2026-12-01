package BinarySearchTree;
import java.util.ArrayList;
import java.util.Stack;

public class Test {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    public static void inorder (Node root,ArrayList<Integer> list){
        if(root==null) return;

        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right,list);

    }
    public static ArrayList<Integer> mergeBST (Node root1, Node root2){

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();

        inorder(root1, list);   // Store the inorder traversals (sorted order of both lists)
        inorder(root2, list2);

        int i=0, j = 0;

        while (i<list.size() && j<list2.size()){
            if(list.get(i) < list2.get(j)){
                result.add(list.get(i));
                i++;
            } else {
                result.add(list2.get(j));
                j++;
            }
        }
        // Store remaining elements from one of the empty lists.
        while (i<list.size()){
            result.add(list.get(i));
            i++;
        }
        while (j<list.size()){
            result.add(list2.get(j));
            j++;
        }
        return result;

    }

    public static void main (String[] args){
        Node root1 = new Node(3);
        root1.left = new Node(1);
        root1.right = new Node(5);

        Node root2 = new Node(4);
        root2.left = new Node(2);
        root2.right = new Node(6);

        ArrayList<Integer> result = mergeBST(root1,root2);
        System.out.println(result);  // Check if the resultant array is sorted
        Node balancedRoot = createBST(result ,0,result.size() - 1);
        System.out.println(balancedRoot);
    }

}



