import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {

//    treee  node information
    static class TreeNode{
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int value){
            this.data = value;
            this.left = null;
            this.right = null;

        }
    }
//    method to create tree
    public static TreeNode createTree(Scanner sc){

        // take input
        System.out.println("Enter the Data : ");
        int value = sc.nextInt();
        // input == -1 you do not have any node to add here in the tree,
        if(value == -1){
            return null;
        }
        // valid input =
        // ek case cud solve karege  root node create kar deta hu
        TreeNode root = new TreeNode(value);

        // left sub tree recursion se banba duga
        System.out.println("Going to the left of " + root.data);
        root.left = createTree(sc);

        // right sub tree bi recursion se
        System.out.println("Going to the right of " + root.data);
        root.right = createTree(sc);

        // return the root node
        return root;

    }
    public static void levelOrderTraversal(TreeNode root){
        if(root == null){
            // can not print anything
            System.out.println("can not find anything");
            return;
        }
//        create queue
        Queue<TreeNode> q = new LinkedList<>();
        // inital stae maintain
        q.offer(root);

        // main logic
        while (!q.isEmpty()){
            TreeNode front = q.poll();
            System.out.print(front.data + ",");

            // for left child
            if(front.left != null) {
                q.offer(front.left);
            }
            // for right child exist
            if(front.right != null){
                q.offer(front.right);
            }

        }


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeNode root = createTree(sc);
        System.out.print("Level order traversal :");
        levelOrderTraversal(root);
        sc.close();

    }
}
