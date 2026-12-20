//Approach 1 : Using two pass
//Time Complexity - O(N);
//Space Complexity - O(N);

import java.io.*;
import java.util.*;

class Node{
    int data;
    Node next;
    Node(int val){
        data = val;
    }
}

public class Solution {
    public static Node sort(Node head){
        if(head == null || head.next == null) return head;
        
        Node dummy = new Node(-1);
        Node last = dummy;
        //odd values
        Node temp = head;
        while(temp != null){
            if(temp.data % 2 != 0){
                Node newnode = new Node(temp.data);
                last.next = newnode;
                last = newnode;
            }
            temp = temp.next;
        }
        if(dummy.next == null) return head;
        
        temp = head;
        while(temp != null){
            if(temp.data % 2 == 0){
                Node newnode = new Node(temp.data);
                last.next = newnode;
                last = newnode;
            }
            temp = temp.next;
        }
        
        return dummy.next;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();
        
        //base case
        if(val == -1) return;
        
        Node head = new Node(val);
        Node last = head;
        while(true){
            val = sc.nextInt();
            if(val == -1) break;
            Node newNode = new Node(val);
            last.next = newNode;
            last = newNode;
        }
        
        head = sort(head);
        
        while(head != null){
            System.out.print(head.data+" ");
            head = head.next;
        }
    }
}



//Approach 2 : Using four pointer
//Time Complexity - O(N);
//Space Complexity - O(1);

import java.io.*;
import java.util.*;

class Node{
    int data;
    Node next;
    Node(int val){
        data = val;
    }
}

public class Solution {
    public static Node sort(Node head){
        if(head == null || head.next == null) return head;
        
        Node evenHead = null,evenLast = null;
        Node oddHead = null,oddLast = null;
        Node temp = head;
        while(temp != null){
            if(temp.data % 2 == 0){
                if(evenHead == null){
                    evenHead = evenLast = temp;
                }else{
                    evenLast.next = temp;
                    evenLast = temp;
                }
            }else{
                if(oddHead == null){
                    oddHead = oddLast = temp;
                }else{
                    oddLast.next = temp;
                    oddLast = temp;
                }
            }
            temp = temp.next;
        }
        if(evenHead == null) return oddHead;
        if(oddHead == null) return evenHead;
        
        oddLast.next = null;
        evenLast.next = null;
        
        oddLast.next = evenHead;
        return oddHead;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val = sc.nextInt();
        
        //base case
        if(val == -1) return;
        
        Node head = new Node(val);
        Node last = head;
        while(true){
            val = sc.nextInt();
            if(val == -1) break;
            Node newNode = new Node(val);
            last.next = newNode;
            last = newNode;
        }
        
        head = sort(head);
        
        while(head != null){
            System.out.print(head.data+" ");
            head = head.next;
        }
    }
}
