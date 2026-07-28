import java.util.*;

public class TreeTemplate {


    // Tree Node
    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;


        TreeNode(int val) {

            this.val = val;
            left = null;
            right = null;
        }
    }



    // Preorder Traversal
    // Root -> Left -> Right

    static void preorder(TreeNode root) {

        if(root == null)
            return;


        System.out.print(root.val + " ");

        preorder(root.left);

        preorder(root.right);
    }



    // Inorder Traversal
    // Left -> Root -> Right

    static void inorder(TreeNode root) {

        if(root == null)
            return;


        inorder(root.left);

        System.out.print(root.val + " ");

        inorder(root.right);
    }



    // Postorder Traversal
    // Left -> Right -> Root

    static void postorder(TreeNode root) {

        if(root == null)
            return;


        postorder(root.left);

        postorder(root.right);

        System.out.print(root.val + " ");
    }



    // Level Order Traversal
    // BFS on Tree

    static void levelOrder(TreeNode root) {

        if(root == null)
            return;


        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);


        while(!q.isEmpty()) {

            TreeNode node = q.poll();


            System.out.print(node.val + " ");


            if(node.left != null)
                q.add(node.left);


            if(node.right != null)
                q.add(node.right);
        }
    }



    // Height of Binary Tree

    static int height(TreeNode root) {

        if(root == null)
            return 0;


        return 1 + Math.max(height(root.left),
                            height(root.right));
    }



    // Count Nodes

    static int countNodes(TreeNode root) {

        if(root == null)
            return 0;


        return 1 + countNodes(root.left)
                 + countNodes(root.right);
    }



    // Search in Binary Tree

    static boolean search(TreeNode root, int x) {

        if(root == null)
            return false;


        if(root.val == x)
            return true;


        return search(root.left,x) ||
               search(root.right,x);
    }



    // Diameter of Binary Tree

    static int diameterAns = 0;


    static int diameter(TreeNode root) {

        diameterAns = 0;

        diameterDFS(root);

        return diameterAns;
    }


    static int diameterDFS(TreeNode root) {

        if(root == null)
            return 0;


        int left = diameterDFS(root.left);

        int right = diameterDFS(root.right);


        diameterAns = Math.max(
                diameterAns,
                left + right
        );


        return 1 + Math.max(left,right);
    }



    // Lowest Common Ancestor

    static TreeNode LCA(TreeNode root,
                        TreeNode a,
                        TreeNode b) {


        if(root == null || root == a || root == b)
            return root;


        TreeNode left = LCA(root.left,a,b);

        TreeNode right = LCA(root.right,a,b);



        if(left != null && right != null)
            return root;


        return left != null ? left : right;
    }



    // Binary Search Tree Insert

    static TreeNode insert(TreeNode root,int val) {


        if(root == null)
            return new TreeNode(val);



        if(val < root.val)

            root.left = insert(root.left,val);


        else

            root.right = insert(root.right,val);



        return root;
    }



    // BST Search

    static boolean bstSearch(TreeNode root,int x) {


        if(root == null)
            return false;


        if(root.val == x)
            return true;


        if(x < root.val)

            return bstSearch(root.left,x);


        return bstSearch(root.right,x);
    }



    // Main

    public static void main(String[] args) {


        /*
              Example Tree

                    1
                   / \
                  2   3
                 / \
                4   5

        */


        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);

        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);

        root.left.right = new TreeNode(5);



        System.out.println("Preorder:");
        preorder(root);


        System.out.println("\nInorder:");
        inorder(root);


        System.out.println("\nPostorder:");
        postorder(root);


        System.out.println("\nLevel Order:");
        levelOrder(root);


        System.out.println("\nHeight: " + height(root));

        System.out.println("Nodes: " + countNodes(root));

        System.out.println("Search 5: " + search(root,5));

    }
}
