/*
 * [백준 silver] 창고 다각형
 * https://acmicpc.net/problem/2304
 */

// 최고점을 찾고, 최고점 좌, 우의 형태를 생각하여 구한다

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int n = Integer.parseInt(br.readLine());

        int[][] arr = new int[n][2];

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());

            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int answer = 0;
        int lo = arr[0][0];
        int max = arr[0][1];
        int maxIdx = 0;

        for(int i = 0; i < n; i++){
            if(arr[i][1] > max){
                answer += max * (arr[i][0] - lo);
                max = arr[i][1];
                lo = arr[i][0];
                maxIdx = i;
            }
        }

        int max2 = arr[n-1][1];
        int lo2 = arr[n-1][0];

        for(int i = n - 1; i >= maxIdx; i--){
            if(arr[i][1] >= max2){
                answer += max2 * (lo2 - arr[i][0]);
                max2 = arr[i][1];
                lo2 = arr[i][0];
            }
        }

        answer += arr[maxIdx][1];

        System.out.println(answer);
    }
}