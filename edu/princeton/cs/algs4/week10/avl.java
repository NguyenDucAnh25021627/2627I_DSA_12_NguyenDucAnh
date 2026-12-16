package edu.princeton.cs.algs4.week10;

//AVL

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class Node {
    int val;
    int ht;
    Node left;
    Node right;

    static Node newNode(int data) {
        Node temp = new Node();
        temp.val = data;
        temp.left = null;
        temp.right = null;
        return temp;
    }


    static int ht_hidden(Node T)
    {
        int lh, rh;
        if (T == null)
        {
            return(0);
        }
        if (T.left == null)
        {
            lh = 0;
        }
        else
        {
            lh = 1 + T.left.ht;
        }
        if (T.right == null)
        {
            rh = 0;
        }
        else
        {
            rh = 1 + T.right.ht;
        }
        if (lh > rh)
        {
            return(lh);
        }
        return(rh);
    }
    static Node rotate_right_hidden(Node x)
    {
        Node y;
        y = x.left;
        x.left = y.right;
        y.right = x;
        x.ht = ht_hidden(x);
        y.ht = ht_hidden(y);
        return(y);
    }
    static Node  rotate_left_hidden(Node x)
    {
        Node y;
        y = x.right;
        x.right = y.left;
        y.left = x;
        x.ht = ht_hidden(x);
        y.ht = ht_hidden(y);
        return(y);
    }
    static Node RR_hidden(Node T)
    {
        T = rotate_left_hidden(T);
        return(T);
    }
    static Node LL_hidden(Node T)
    {
        T = rotate_right_hidden(T);
        return(T);
    }
    static Node LR_hidden(Node T)
    {
        T.left = rotate_left_hidden(T.left);
        T = rotate_right_hidden(T);
        return(T);
    }
    static Node RL_hidden(Node T)
    {
        T.right = rotate_right_hidden(T.right);
        T = rotate_left_hidden(T);
        return(T);
    }
    static int BF_hidden(Node T)
    {
        int lh, rh;
        if (T == null)
        {
            return(0);
        }
        if (T.left == null)
        {
            lh = 0;
        }
        else
        {
            lh = 1 + T.left.ht;
        }
        if (T.right == null)
        {
            rh = 0;
        }
        else
        {
            rh = 1 + T.right.ht;
        }
        return(lh - rh);
    }
    static void inorder_hidden(Node T)
    {
        if (T != null)
        {
            inorder_hidden(T.left);
            // printf("%d(BF=%d) ", T->val, BF_hidden(T));
            System.out.print(T.val+"(BF="+BF_hidden(T)+") ");
            inorder_hidden(T.right);
        }
    }

    static void preorder_hidden(Node T)
    {
        if (T != null)
        {
            System.out.print(T.val+"(BF="+BF_hidden(T)+") ");
            preorder_hidden(T.left);
            preorder_hidden(T.right);
        }
    }



    static Node hiddenInsert(Node T,int x)
    {
        if (T == null)
        {
            T = newNode(x);
        }
        else if (x > T.val)
        {
            T.right = hiddenInsert(T.right, x);
            if (BF_hidden(T) == -2)
            {
                if (x > T.right.val)
                {
                    T = RR_hidden(T);
                }
                else
                {
                    T = RL_hidden(T);
                }
            }
        }
        else if (x < T.val)
        {
            T.left = hiddenInsert(T.left, x);
            if (BF_hidden(T) == 2){
                if (x < T.left.val)
                {
                    T = LL_hidden(T);
                }
                else
                {
                    T = LR_hidden(T);
                }
            }
        }
        T.ht = ht_hidden(T);
        return(T);
    }

    /* Class node is defined as :
    class Node
        int val;	//Value
        int ht;		//Height
        Node left;	//Left child
        Node right;	//Right child

    */
    static int height(Node n) {
        return (n == null) ? -1 : n.ht;
    }

    static void updateHeight(Node n) {
        n.ht = 1 + Math.max(height(n.left), height(n.right));
    }

    static int getBalanceFactor(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    static Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    static Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    static Node insert(Node node, int val) {
        if (node == null) {
            return Node.newNode(val); // ensure ht is 0 on a new leaf
        }

        if (val < node.val) {
            node.left = insert(node.left, val);
        } else if (val > node.val) {
            node.right = insert(node.right, val);
        } else {
            return node; // duplicate key; adjust if your problem allows duplicates
        }

        updateHeight(node);
        int bf = getBalanceFactor(node);

        // Left heavy
        if (bf > 1) {
            if (val > node.left.val) { // Left-Right
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node); // Left-Left
        }

        // Right heavy
        if (bf < -1) {
            if (val < node.right.val) { // Right-Left
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node); // Right-Right
        }

        return node;
    }

}

public class avl {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        int n;
        Scanner in = new Scanner(System.in);
        n=in.nextInt();


        Node root=null;

        for(int i=0;i<n;i++)
        {
            int val;
            val=in.nextInt();
            root=root.hiddenInsert(root,val);
        }
        int nv;
        nv=in.nextInt();
        root=root.insert(root,nv);
        Node.inorder_hidden(root);
        System.out.println("");
        Node.preorder_hidden(root);
        System.out.println("");
    }
}
