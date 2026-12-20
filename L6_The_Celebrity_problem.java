//Approach 1 : Using looping
//Time Complexity - O(N^2);
//Space Complexity - O(1);

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][] arr = new int[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        int ans = -1;
        
        for(int row = 0;row < N;row++){
            boolean flag = true;
            for(int p=0;p<N;p++){
                if(p != row){
                    if(arr[row][p] != 0 || arr[p][row] != 1){
                        flag = false;
                        break;
                    }
                }
            }
            if(flag) ans = row;
        }
        System.out.print(ans == -1 ? "No Celebrity" : ans);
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
        int[][] arr = new int[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<N;i++) stack.push(i);
        
        while(stack.size() > 1){
            int a = stack.pop();
            int b = stack.pop();
            
            if(arr[a][b] == 0 && arr[b][a] == 1){
                stack.push(a);
            }else{
                stack.push(b);
            }
        }
        int ans = stack.peek();
        for(int i=0;i<N;i++){
            if(i != ans){
                if(arr[ans][i] != 0 || arr[i][ans] != 1){
                    System.out.print("No Celebrity");
                    return;
                }
            }
        }
        System.out.print(ans);
    }
}





