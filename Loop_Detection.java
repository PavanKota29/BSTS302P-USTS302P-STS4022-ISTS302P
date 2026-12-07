//Approach 1 : Using HashSet
//Time Complexity - O(N);
//Space Complexity - O(N);

import java.io.*;
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int val){
        data=val;
    }
}
public class Solution {
    
    public static boolean findCycle(Node head){
        HashSet<Node> vis =new HashSet<>();
        Node temp = head;
        while(temp != null){
            if(vis.contains(temp)){
                return true;
            }
            vis.add(temp);
            temp = temp.next;
        }
        return false;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int val = sc.nextInt();
        Node head = new Node(val);
        Node last = head;
        
        HashMap<Integer,Node> map = new HashMap<>();
        map.put(val,head);
        
        for(int i=1;i<N;i++){
            val = sc.nextInt();
            
            if(map.containsKey(val)){
                last.next = map.get(val);
                break;
            }
            Node newNode = new Node(val);
            last.next = newNode;
            last = newNode;
            map.put(val,newNode);
        }
        
        boolean res = findCycle(head);
        System.out.print(res ? "YES" : "NO");
        
    }
}

//Approach 2 : Floyd's Cycle Detection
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
    
    public static boolean findCycle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int val = sc.nextInt();
        Node head = new Node(val);
        Node last = head;
        
        HashMap<Integer,Node> map = new HashMap<>();
        map.put(val,head);
        
        for(int i=1;i<N;i++) {
            val = sc.nextInt();
            if(map.containsKey(val)){
                last.next = map.get(val);
                break;
            }
            Node newnode = new Node(val);
            last.next = newnode;
            last = newnode;
            map.put(val, newnode);
        }
        
        boolean res = findCycle(head);
        System.out.print(res ? "YES" : "NO");
    }
}



