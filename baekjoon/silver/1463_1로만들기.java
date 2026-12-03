/*
 * [백준 silver] 1로 만들기
 * https://acmicpc.net/problem/1463
 */

// bfs 풀이
//import java.util.*;
//import java.io.*;
//
//public class Main{
//    public static void main(String[] args) throws IOException{
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        int n = Integer.parseInt(br.readLine());
//
//        Queue<int[]> q = new LinkedList<>();
//
//        q.offer(new int[] {n, 0});
//
//        while(!q.isEmpty()){
//            int[] now = q.poll();
//
//            if(now[0] == 1){
//                System.out.println(now[1]);
//                return;
//            }
//            else{
//                if(now[0] % 3 == 0){
//                    q.offer(new int[] {now[0] / 3, now[1] + 1});
//                }
//
//                if(now[0] % 2 == 0){
//                    q.offer(new int[] {now[0] / 2, now[1] + 1});
//                }
//
//                q.offer(new int[] {now[0] - 1, now[1] + 1});
//            }
//        }
//    }
//}

// dp 풀이
import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[1000001];

        Arrays.fill(arr, 99999);

        arr[1] = 0;

        for (int i = 1; i < n; i++) {
            int next = arr[i] + 1;

            if (i * 3 <= n){
                arr[i * 3] = Math.min(arr[i * 3], next);
            }

            if (i * 2 <= n){
                arr[i * 2] = Math.min(arr[i * 2], next);
            }

            arr[i + 1] = Math.min(arr[i + 1], next);
        }

        System.out.println(arr[n]);
    }
}