/*
 * [백준 silver] 제로
 * https://acmicpc.net/problem/10773
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Stack<Integer> st = new Stack<>();

        int k = Integer.parseInt(br.readLine());

        for(int i = 0; i < k; i++){
            int num = Integer.parseInt(br.readLine());

            if(num == 0){
                st.pop();
            }
            else{
                st.push(num);
            }
        }

        int answer = 0;

        while(!st.isEmpty()){
            answer += st.pop();
        }

        System.out.println(answer);
    }
}