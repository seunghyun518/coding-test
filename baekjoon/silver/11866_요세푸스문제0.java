/*
 * [백준 silver] 요세푸스 문제 0
 * https://acmicpc.net/problem/11866
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        for(int i = 1; i <= n; i++){
            arr[i - 1] = i;
        }

        int count = 1;
        int idx = 0;
        int aidx = 0;

        int[] answer = new int[n];

        while(aidx < n){

            if(count % k == 0 && arr[idx % n] != 0){
                answer[aidx] = arr[idx % n];
                aidx++;
                arr[idx % n] = 0;
            }

            idx++;

            if(arr[idx % n] != 0){
                count++;
            }
        }

        System.out.print("<");

        for(int i = 0; i < n - 1; i++){
            System.out.print(answer[i] + ", ");
        }

        System.out.println(answer[n - 1] + ">");
    }
}