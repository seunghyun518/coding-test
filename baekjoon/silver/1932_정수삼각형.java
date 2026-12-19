/*
 * [백준 silver] 정수 삼각형
 * https://acmicpc.net/problem/1932
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int n = Integer.parseInt(br.readLine());
        int[][] tri = new int[n][n];
        int[] arr = new int[n];
        int[] prev = new int[n];
        int answer = 0;

        for(int i = 1; i < n + 1; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < i; j++){
                tri[i - 1][j] = Integer.parseInt(st.nextToken());
                }
            }

        arr[0] = tri[0][0];
        prev[0] = tri[0][0];

        for(int i = 2; i < n + 1; i++){
            for(int j = 0; j < i; j++){
                if(j == 0){
                    arr[j] = prev[j] + tri[i - 1][j];
                }
                else if(j == i - 1){
                    arr[j] = prev[j - 1] + tri[i - 1][j];
                }
                else{
                    arr[j] = Math.max(prev[j - 1] + tri[i-1][j], prev[j] + tri[i-1][j]);
                }
            }

            for(int j = 0; j < n; j++){
                prev[j] = arr[j];
            }
        }

        for(int i = 0; i < n; i++){
            answer = Math.max(answer, arr[i]);
        }
        System.out.println(answer);
    }
}