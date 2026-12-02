/*
 * [백준 silver] 신입 사원
 * https://acmicpc.net/problem/1946
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int t = Integer.parseInt(br.readLine());

        for(int i = 0; i < t; i++){
            int n = Integer.parseInt(br.readLine());
            int[][] arr = new int[n][2];

            int answer = 0;

            for(int j = 0; j < n; j++){
                st = new StringTokenizer(br.readLine());
                arr[j][0] = Integer.parseInt(st.nextToken());
                arr[j][1] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
            int min = arr[0][1];

            for(int j = 1; j < n; j++){
                if(arr[j][1] > min){
                    answer++;
                }
                else{
                    min = arr[j][1];
                }
            }

            System.out.println(n - answer);
        }
    }
}