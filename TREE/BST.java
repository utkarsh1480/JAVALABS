import java.util.*;
import java.util.LinkedList;
public class BST {
    static class Node{
        int data; 
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;    
            this.right = null;
        }
    }
    public static ArrayList<Integer> printIn(Node nd, ArrayList<Integer> li){
        if(nd == null){
            return ;
        }
        printIn(nd.left);
       li.add(nd.data);
        printIn(nd.right);
        return li;
    }

    public static void LevelOrder(Node nd, Queue<Node> q){
        if(nd == null){
            return;
        }
        q.add(nd);
        q.add(null);
        while(!q.isEmpty()){
         Node currNode = q.remove();
         if(currNode == null){
            if(q.isEmpty()){
                break;
            } else{
                System.out.println();
                q.add(null);
            }
         } else{
            System.out.print(currNode.data + " ");
            if(currNode.left != null){
                q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                    }
         }





        }
    }
    public static int Height(Node nd){
        if(nd == null){
                return 0;
        }
        int lf = Height(nd.left);
        int rh = Height(nd.right);
        return Math.max(lf, rh)+1;
    }
    public static Node Balance(int arr[], int st , int end){
       if(st > end){
        return null;
       }
       int mid = (st+end)/2;
       Node root = new Node(arr[mid]);
       root.left = Balance(arr , st , mid-1);
       root.right = Balance(arr , mid+1, end);
       return root;

    }
       public static void main(String[] args) {
           Node nd = new Node(8);
        // int arr[] = {3 , 6 , 5 , 8, 10, 11, 12};
        // int st = 0;
        // int end = arr.length-1;
        // System.out.println(Balance(arr, st, end).data);

           nd.left = new Node(6);
           nd.right = new Node(10);
           nd.left.left = new Node(5);
           nd.left.left.left = new Node (3);

           nd.right.right = new Node(11);
           nd.right.right.right = new Node(12);
           ArrayList<Integer> li = new ArrayList<>();
            printIn(nd, li);
        //    Queue<Node> q = new LinkedList<>();
        // //    LevelOrder(nd, q);
        //    System.out.println(Height(nd)-1);
       }
    }

