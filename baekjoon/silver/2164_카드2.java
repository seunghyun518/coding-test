/*
 * [백준 silver] 카드2
 * https://acmicpc.net/problem/2164
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Queue<Integer> q = new LinkedList<>();

        int n = Integer.parseInt(br.readLine());

        for(int i = 1; i < n + 1; i++){
            q.offer(i);
        }

        while(q.size() != 1){
            q.poll();
            q.offer(q.poll());
        }

        System.out.println(q.poll());
    }
}