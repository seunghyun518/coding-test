/*
 * [백준 silver] 트럭
 * https://acmicpc.net/problem/13335
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 트럭의 개수
        int n = Integer.parseInt(st.nextToken());

        // 다리의 길이
        int w = Integer.parseInt(st.nextToken());

        // 다리의 최대 하중
        int l = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int[] truck = new int[n + 1];

        for(int i = 0; i < n; i++){
            truck[i] = Integer.parseInt(st.nextToken());
        }

        truck[n] = l;

        int answer = 0;

        LinkedList<Integer> q = new LinkedList<>();

        for(int i = 0; i < w; i++){
            q.offer(0);
        }

        int idx = 0;

        while(idx != n + 1){
            answer++;

            q.poll();

            int weight = 0;

            for(int i = 0; i < q.size(); i++){
                weight += q.get(i);
            }

            if(weight + truck[idx] <= l){
                q.offer(truck[idx]);
                idx++;
            }
            else{
                q.offer(0);
            }
        }

        System.out.println(answer);
    }
}