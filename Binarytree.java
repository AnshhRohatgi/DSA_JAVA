// import java.util.*;

class BT{
static class Node {
    int data;
    Node left;
        Node right;
        
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Binary_tree {
        static int index = -1;

        public static Node buildtree(int Nodes[]) {
            index++;
            if (Nodes[index] == -2) {
                return null;
            }
            
            Node newnode = new Node(Nodes[index]);
            newnode.left = buildtree(Nodes);
            newnode.right = buildtree(Nodes);
            
            return newnode;
        }
    }

    public static void preorder(Node root){
        if(root == null){
            System.out.print(-1+" ");
            return;
        }

        System.out.print(root.data+"\n");
        preorder(root.left);
        preorder(root.right);
    } 

    public static void postorder(Node root){
        if(root == null){
            System.out.print(-1+" ");
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+"\n");
    }

    public static void inorder(Node root){
        if(root == null){
            System.out.print(-1+" ");
            return;
        }

        preorder(root.left);
        System.out.print(root.data+"\n");
        preorder(root.right);
    } 

}

public class Binarytree {
    public static void main(String[] args) {
        int nodes[] = {1,2,4,-2,-2,5,-2,-2,3,-2,6,-2,9,-2,-2};
        BT.Node root = BT.Binary_tree.buildtree(nodes);
        // System.out.println(root.data);
        System.out.println("PREORDER ->");
        BT.preorder(root);
        System.out.println("POSTORDER ->");
        BT.postorder(root);
        System.out.println("INORDER ->");
        BT.inorder(root);
    }

}

