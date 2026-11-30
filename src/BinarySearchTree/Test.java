package BinarySearchTree;
import java.util.Stack;

public class Test {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    Stack<Node> s = new Stack<>();
    public Test (Node root){
        pushLeft(root);
    }
    private void pushLeft (Node root){
        while (root != null){
            s.push(root);
            root = root.left;
        }
    }
    public int next(){
        Node ans = s.peek();
        s.pop();

        if(ans.right != null ){
            pushLeft(ans.right);
        }
        return ans.data;
    }
    public boolean hasNext(){
        return !s.isEmpty();
    }

    public static void main(String[] args) {

/*                7
                /   \
               3    15
                  /    \
                 9      20                  */

        Node root = new Node(7);
        root.left = new Node(3);
        root.right = new Node(15);
        root.right.left = new Node(9);
        root.right.right = new Node(20);

        // Create BST Iterator
        Test iterator = new Test(root);

        // Print elements in ascending order
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " -> ");
        }
    }

}
