/*
 * [백준 silver] 스택
 * https://acmicpc.net/problem/10828
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[100000];
        int idx = 0;

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();

            if(command.equals("push")){
                arr[idx] = Integer.parseInt(st.nextToken());
                idx++;
            }
            else if(command.equals("pop")){
                if(idx > 0){
                    System.out.println(arr[idx - 1]);
                    idx--;
                }
                else{
                    System.out.println("-1");
                }
            }
            else if(command.equals("size")){
                System.out.println(idx);
            }
            else if(command.equals("empty")){
                if(idx == 0){
                    System.out.println("1");
                }
                else{
                    System.out.println("0");
                }
            }
            else{
                if(idx > 0){
                    System.out.println(arr[idx - 1]);
                }
                else{
                    System.out.println("-1");
                }
            }
        }

    }
}