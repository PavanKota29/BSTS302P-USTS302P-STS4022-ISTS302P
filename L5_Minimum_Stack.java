//Approach 1 : Using two Stack (Hackerrank)
//Time Complexity - O(1);
//Space Complexity - O(N);

import java.io.*;
import java.util.*;

class MinStack{
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();
    
    void push(int val){
        stack.push(val);
        if(minStack.isEmpty() || val < minStack.peek()){
           minStack.push(val); 
        }
    }
    int getMin(){
        return minStack.peek();
    }
}

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int T=  sc.nextInt();
       while(T-- > 0){
        MinStack min = new MinStack();
        int N = sc.nextInt();
        for(int i=0;i<N;i++){
            int val = sc.nextInt();
            min.push(val);
        }
        
        System.out.println(min.getMin());
       }
    }
}


//Approach 2 : Using two Stack (Leetcode)
//Time Complexity - O(1);
//Space Complexity - O(N);

class MinStack {
    Stack<Integer> stack,minStack;
    public MinStack() {
        stack = new Stack<Integer>();
        minStack = new Stack<Integer>();
    }
    
    public void push(int value) {
        stack.push(value);
        if(minStack.isEmpty() || value <= minStack.peek()){
            minStack.push(value);
        }
    }
    
    public void pop() {
        if(stack.isEmpty())return;
        int popped = stack.pop();
        if(!minStack.isEmpty() && popped == minStack.peek()){
            minStack.pop();
        }        
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */


