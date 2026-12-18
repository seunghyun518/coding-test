/*
 * [백준 silver] 숨바꼭질
 * https://acmicpc.net/problem/1697
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        Queue<int[]> q = new LinkedList<>();
        boolean[] visited = new boolean[1000001];

        q.offer(new int[] {k, 0});
        visited[k] = true;

        while(!q.isEmpty()){
            int now[] = q.poll();

            if(now[0] == n){
                System.out.println(now[1]);
                return;
            }
            if(now[0] % 2 == 0 && !visited[now[0] / 2]){
                q.offer(new int[] {now[0] / 2, now[1] + 1});
                visited[now[0] / 2] = true;
            }

            if(now[0] > 0 && !visited[now[0] - 1]){
                q.offer(new int[] {now[0] - 1, now[1] + 1});
                visited[now[0] - 1] = true;
            }

            if(now[0] < 100000 && !visited[now[0] + 1]){
                q.offer(new int[] {now[0] + 1, now[1] + 1});
                visited[now[0] + 1] = true;
            }
        }
    }
}
