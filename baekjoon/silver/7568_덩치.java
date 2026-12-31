/*
 * [백준 silver] 덩치
 * https://acmicpc.net/problem/7568
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int n = Integer.parseInt(br.readLine());

        int[][] arr = new int[n][3];

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());

            int weight = Integer.parseInt(st.nextToken());
            int height = Integer.parseInt(st.nextToken());

            arr[i] = new int[] {weight, height, 1};
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(arr[i][0] < arr[j][0] && arr[i][1] < arr[j][1]){
                    arr[i][2] += 1;
                }
            }
        }

        for(int i = 0; i < n; i++){
            System.out.print(arr[i][2] + " ");
        }
    }
}