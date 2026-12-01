/*
 * [백준 silver] 자리 신청
 * https://acmicpc.net/problem/32943
 */

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int x = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[][] arr = new int[k][3];

        for(int i = 0; i < k; i++){
            st = new StringTokenizer(br.readLine());

            int t = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());
            int n = Integer.parseInt(st.nextToken());

            arr[i][0] = t;
            arr[i][1] = s;
            arr[i][2] = n;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int[] student = new int[100001];
        int[] seat = new int[100001];

        for(int[] log : arr){
            int s = log[1];
            int n = log[2];

            if(seat[s] == 0 && student[n] == 0){
                seat[s] = n;
                student[n] = s;
            }
            else if(seat[s] == 0 && student[n] != 0) {
                seat[s] = n;
                seat[student[n]] = 0;
                student[n] = s;
            }
        }
        for(int i : student){
            if(i != 0){
                System.out.println(seat[i] + " " + i);
            }
        }
    }
}