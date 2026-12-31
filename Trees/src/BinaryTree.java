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
//    level ofer traversal but in  extra newline
    public static void modifiedLevelOrderTraversal(TreeNode root){
        if(root == null){
            return;
        }
        // intial state
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);
        // null in q show that all nodes of current level are inside the queue

        // main logic
        while (!q.isEmpty()){
            TreeNode front = q.poll();

            if(front == null){
                // it means all node from current printed
                // shift to new line

                System.out.println();

                // coz all child nodes are already inside the quuee
                // that's why we need to push a null separator
                // to indicate the end or fish of the child level

            if(!q.isEmpty()){
                q.offer(null);
            }


            }
            else {
            // front != null
                // valid node
                System.out.print(front.data + ",");

                //check if left child exist then push
                if(front.left != null){
                    q.offer(front.left);
                }

                // check if left child exist then push
                if(front.right != null){
                    q.offer(front.right);
                }
            }

        }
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


    public  static void inorderTraversal(TreeNode root){
        // base case
        if(root == null){
            return;
        }
//        inorder lnr
        // L left sub tree recursion
        inorderTraversal(root.left);
        // N root node or current node
        System.out.println(root.data);
        // R Right Sub true
        inorderTraversal(root.right);
    }

    public static void preOrderTraversal(TreeNode root){
        // NLR
        // base case
        if(root == null){
            return;
        }
        // N root node
        System.out.println(root.data);
        // Left tree
        preOrderTraversal(root.left);
        // Right tree
        preOrderTraversal(root.right);
    }

    public static void postOrderTraversal(TreeNode root){
        // base case
        if(root == null){
            return;
        }
        // // LRN
        // left
        postOrderTraversal(root.left);

        // Right
        postOrderTraversal(root.right);

        // N root node
        System.out.println(root.data);
    }

    public static void revPostOrderTraversal(TreeNode root){
        // base case
        if(root == null){
            return;
        }
        // NRL
        // N root node
        System.out.println(root.data);

        // R right node
        revPostOrderTraversal(root.right);

        // L Left node
        revPostOrderTraversal(root.left);
    }

    public static void revPreOrderTraversal(TreeNode root){
        // base case
        if(root == null){
            return;
        }
        // RLN
        // R right node
        revPreOrderTraversal(root.right);

        // Left node
        revPreOrderTraversal(root.left);
        // N root node
        System.out.println(root.data);
    }
    public static int countLeafNodes(TreeNode root){
        // base case
        if(root == null){
            return 0;
        }
        // NLR LNR LRN
        int currentNodeStatus = 0;
        if(root.left == null && root.right == null){
            currentNodeStatus++;
        }
        // ek case hum solve kare ge baki recurison

        int leafNodeInLST = countLeafNodes(root.left);
        int leafNodeInRST = countLeafNodes(root.right);

        int ans = currentNodeStatus + leafNodeInLST + leafNodeInRST;
        return ans;

    }
    public static boolean searchNode(TreeNode root , int target){
        // base case
        if(root == null){
            return false;
        }
        // NLR
        if(root.data == target){
            // found
            return true;
        }
        // but if current not target
        // L
        boolean leftKaAns = searchNode(root.left,target);
//        if(leftKaAns == true){
//            return true;
//        }
        // R
        boolean rightKaAns = searchNode(root.right,target);
//        if(rightKaAns == true){
//            return true;
//        }
//        else{
//            return false;
//        }

        // this approach will be work or tun do not answer ka or bi kar sakte ho
        boolean finalAns = leftKaAns || rightKaAns;
        return finalAns;


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeNode root = createTree(sc);
//        System.out.print("Level order traversal :");
//        levelOrderTraversal(root);
//        modifiedLevelOrderTraversal(root);
//        inorderTraversal(root);
//        preOrderTraversal(root);


//         postOrderTraversal(root);
//        revPostOrderTraversal(root);
//        revPreOrderTraversal(root);
//        System.out.println("Leaf Node :- " + countLeafNodes(root));
        System.out.println("7 present or not : " + searchNode(root,7));

        sc.close();

    }
}
