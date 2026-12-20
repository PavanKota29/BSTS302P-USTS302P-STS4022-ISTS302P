//Approach 1 : Using looping
//Time Complexity - O(N^2);
//Space Complexity - O(N);

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] price = new int[N];
        
        for(int i=0;i<N;i++) price[i] = sc.nextInt();
        
        int[] span = new int[N];
        
        for(int i=N-1;i>=0;i--){
            int count = 0;
            for(int j=i;j>=0;j--){
                if(price[j] <= price[i]){
                    count++;
                }else{
                    break;
                }
            }
            span[i] = count;
        }
        
        for(int i : span) System.out.print(i+" ");
    }
}


//Approach 2 : Using Stack
//Time Complexity - O(N);
//Space Complexity - O(N);
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] price = new int[N];
        
        for(int i=0;i<N;i++) price[i] = sc.nextInt();
        
        int[] span = new int[N];
        
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<N;i++){
            while(!stack.isEmpty() && price[stack.peek()] <= 
            price[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                span[i] = i+1;
            }else{
                span[i] = i - stack.peek();
            }
            stack.push(i);
        }
        
        for(int i : span) System.out.print(i+" ");
    }
}
