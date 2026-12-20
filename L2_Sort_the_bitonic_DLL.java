//Approach 1 : Spliting and Merging 
//Time Complexity - O(N);
//Space Complexity - O(1);

import java.io.*;
import java.util.*;
class Node{
    int data;
    Node next,prev;
    Node(int val){
        data = val;
    }
}

public class Solution {
    
    public static Node split(Node head){
        Node temp = head;
        while(temp.next != null && 
        temp.data <= temp.next.data){
            temp = temp.next;
        }
        //base case 
        if(temp.next == null) return null;
        Node nextNode = temp.next;
        temp.next = null;
        nextNode.prev = null;
        while(nextNode.next != null) nextNode = nextNode.next;
        return nextNode;
    }
    
    public static Node sort(Node head){
        if(head == null || head.next == null) return head;
        Node list2 = split(head);
        
        if(list2 == null) return head;
        
        Node list1 = head;
        Node dummy = new Node(-1);
        Node temp = dummy;
        
        while(list1 != null && list2 != null){
            if(list2.data <= list1.data){
                Node nextNode =list2.prev;
                temp.next = list2;
                list2.prev = temp;
                list2 = nextNode;
                
            }else{
                Node nextNode =list1.next;
                temp.next = list1;
                list1.next = temp;
                list1 = nextNode;
            }
            temp = temp.next;
        }        
        if(list2 == null){
            temp.next = list1;
            list1.prev = temp;
        }
        while(list2 != null){
            temp.next = list2;
            list2.prev = temp;
            list2 = list2.prev;
            temp = temp.next;
        }
        
        return dummy.next;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int val = sc.nextInt();
            Node head = new Node(val);
            Node last = head;
            while(true){
                val = sc.nextInt();
                if(val == -1) break;
                Node newNode = new Node(val);
                last.next = newNode;
                newNode.prev = last;
                last = newNode;
            }
            
            head = sort(head);
            while(head != null){
                System.out.print(head.data+" ");
                head = head.next;
            }
            System.out.println();
        }
    }
}


//Approach 2 : Using two pointer
//Time Complexity - O(N);
//Space Complexity - O(1);
import java.io.*;
import java.util.*;

class Node{
    int data;
    Node next,prev;
    Node(int val){
        data = val;
    }
}

public class Solution {
    
    public static Node sort(Node head){
        if(head == null || head.next == null) return head;
        
        Node front = head,back = head;
        while(back.next != null){
            back = back.next;
        }
        
        Node dummy = new Node(-1);
        Node curr = dummy;
        while(front != back){
            if(back.data <= front.data){
                Node nextNode = back.prev;
                back.prev = null;
                nextNode.next = null;
                
                curr.next = back;
                back.prev = curr;
                
                back = nextNode;
            }else{
                Node nextNode = front.next;
                front.next = null;
                nextNode.prev = null;
                
                curr.next = front;
                front.prev = curr;
                
                front  = nextNode;
            }
            curr = curr.next;
        }
        curr.next = back;
        front.prev = curr;
        dummy.next.prev = null;
        
        return dummy.next;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int val = sc.nextInt();
            Node head = new Node(val);
            Node last = head;
            
            while(true){
                val = sc.nextInt();
                if(val == -1) break;
                Node newnode = new Node(val);
                last.next = newnode;
                newnode.prev = last;
                last = newnode;
            }
            
            head = sort(head);
            while(head != null){
                System.out.print(head.data+" ");
                head = head.next;
            }
            System.out.println();
        }
    }
}
