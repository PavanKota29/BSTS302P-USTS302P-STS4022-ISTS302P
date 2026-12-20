//Approach 1 : Using stack
//Time Complexity - O(2^N);
//Space Complexity - O(N);

import java.io.*;
import java.util.*;

public class Solution {
    public static void move(Stack<Integer> from,Stack<Integer> to,
    char fromrod,char torod){
        if(to.isEmpty()){
            to.push(from.pop());
            System.out.println(fromrod+" "+torod);
        }else if(from.isEmpty()){
            from.push(to.pop());
            System.out.println(torod+" "+fromrod);
        }else if(from.peek() < to.peek()){
            to.push(from.pop());
            System.out.println(fromrod+" "+torod);
        }else{
            from.push(to.pop());
            System.out.println(torod+" "+fromrod);
        }
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Stack<Integer> S = new Stack<>();
        Stack<Integer> A = new Stack<>();
        Stack<Integer> D = new Stack<>();
        
        char ch1 = 'a', ch2 = 'b', ch3 = 'c';
        
        for(int i=N-1;i>=0;i--){
            S.push(i);
        }
        
        int total_Move = (int) Math.pow(2,N)-1;//(1<<N)-1;
        
        if(N % 2 == 0){
            Stack<Integer> temp = A;
            A = D;
            D = temp;
            
            char ch = ch2;
            ch2 = ch3;
            ch3 = ch;
        }
        
        for(int i=1;i<=total_Move;i++){
            if(i % 3 == 1){
                move(S,D,ch1,ch3);
            }else if(i % 3 == 2){
                move(S,A,ch1,ch2);
            }else if(i % 3 == 0){
                move(A,D,ch2,ch3);
            }
        }
    }
}


//Approach 2 : Using Recursion
//Time Complexity - O(2^N);
//Space Complexity - O(N);

import java.util.*;

public class Main {

    static void towerOfHanoi(int n, char source, char auxiliary, char destination) {

        if (n == 0) {
            return;
        }
        towerOfHanoi(n - 1, source, destination, auxiliary);

        System.out.println(source + " " + destination);

        towerOfHanoi(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        towerOfHanoi(n, 'a', 'b', 'c');
    }
}

