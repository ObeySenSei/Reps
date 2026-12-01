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



}



