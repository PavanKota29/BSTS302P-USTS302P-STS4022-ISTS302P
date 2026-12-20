//Approach 1 : Sorting DLL using Merge Sort
//Time Complexity - O(N log N);
//Space Complexity - O(log N);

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
        Node slow = head,fast = head;
        
        while(fast.next != null && fast.next.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node nextNode = slow.next;
        slow.next = null;
        nextNode.prev = null;
        return nextNode;
    }
    
    public static Node merge(Node list1,Node list2){
        if(list1 == null) return list2;
        if(list2 == null) return list1;
        
        Node dummy = new Node(-1);
        Node curr = dummy;
        while(list1 != null && list2 != null){
            if(list1.data <= list2.data){
                Node nextNode = list1.next;
                list1.next = null;
                curr.next = list1;
                list1.prev = curr;
                list1 = nextNode;
            }else{
                Node nextNode = list2.next;
                list2.next = null;
                curr.next = list2;
                list2.prev = curr;
                list2 = nextNode;
            }
            curr = curr.next;
        }
        
        if(list1 == null){
            curr.next = list2;
            list2.prev = curr;
        }
        
        if(list2 == null){
            curr.next = list1;
            list1.prev = curr;
        }
        
        dummy.next.prev = null;
        return dummy.next;
    }
    
    public static Node mergeSort(Node head){
        if(head == null || head.next == null){
            return head;
        }
        
        Node list1 = head;
        Node list2 = split(head);
        
        list1 = mergeSort(list1);
        list2 = mergeSort(list2);
        
        return merge(list1,list2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int val = sc.nextInt();
        Node head = new Node(val);
        Node last = head;
        
        for(int i=1;i<N;i++){
            val = sc.nextInt();
            Node newnode = new Node(val);
            last.next = newnode;
            newnode.prev = last;
            last = newnode;
        }
        
        head = mergeSort(head);
        
        Node temp = null;
        while(head != null){
            temp = head;
            System.out.print(head.data+" ");
            head = head.next;
        }
        
        System.out.println();
        
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.prev;
        }
    }
}

