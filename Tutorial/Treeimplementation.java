import java.util.LinkedList;
import java.util.Queue;

import org.w3c.dom.Node;
public class Treeimplementation{
    static int coun=0;
        public static class Node{
        Node left;
        Node right;
        int val;
        public Node(int val){
            this.val=val;
        }
    }
    public static void display(Node root){
        if(root==null) return;
        System.out.print(root.val + " --> ");
        if(root.left!=null) System.out.print(root.left.val +" -> ");
        if(root.right!=null) System.out.print(root.right.val +" -> ");
        System.out.println();
        display(root.left);
        display(root.right);
    }
    public static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.val+" -> ");
        coun++;
        preorder(root.left);
        preorder(root.right);
    }
    public static int count(){
        return coun;
    }
    public static int size(Node root){
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static int sumval(Node root){
        if(root==null) return 0;
        return root.val+sumval(root.left)+sumval(root.right);
    }
    public static int maxVal(Node root){
        if(root==null) return 0;
        int a=root.val;
        int b=maxVal(root.left);
        int c=maxVal(root.right);
        return Math.max(a,Math.max(b,c));
    }
    public static int height(Node root){
        if(root==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void inorder(Node root){
        if(root==null) return;
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.val);
    }
    public static void nthlevel(Node root,int n){
        if(root==null) return;
        if(n==1) System.out.println(root.val);
        nthlevel(root.left, n-1);
        nthlevel(root.right, n-1);
    }
   public static void bfs(Node root) {
        Queue<Node> q = new LinkedList<>();
        if (root != null) q.add(root);
        while (!q.isEmpty()) {
            Node temp = q.remove();
            System.out.print(temp.val + " ");
            if (temp.left != null) q.add(temp.left);
            if (temp.right != null) q.add(temp.right);
        }
    }
    public static void main(String[]args){
        Node root=new Node(1);
        Node a=new Node(2);
        Node b=new Node(3);
        root.left=a;
        root.right=b;
        Node c=new Node(4);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(6);
        b.right=e;
        display(root);
        System.out.print("The PreOrder Is:");
        preorder(root);
        int co=count();
        System.out.println("");
        System.out.println("The Count Of The Tree Are:"+co);
        int s=size(root);
        System.out.println("The Size Of The Tree Are:"+s);
        int val=sumval(root);
        System.out.println("The Sum Of The Value Of The Node Are:"+val);
        int max=maxVal(root);
        System.out.println("The Maximum Value In The Tree Are:"+max);
        int height=height(root);
        System.out.println("The Height Of The Tree Is:"+height);
        System.out.println("The Value Of Inorder Are:");
        inorder(root);
        System.out.println("The Value Of PostOrder Are:");
        postorder(root);
        System.out.println("The Nth Level:");
        nthlevel(root, 2);
        System.out.println("THE BFS TREE ARE:");
        bfs(root);
    }
}