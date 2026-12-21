/*
 * [백준 silver] 두 스티커
 * https://acmicpc.net/problem/16937
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(br.readLine());

        int answer = 0;

        int[][] arr = new int[n][2];

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        for(int i = 0; i < n - 1; i++){
            int sh1 = arr[i][0];
            int sw1 = arr[i][1];

            for(int j = i + 1; j < n; j++){
                int sh2 = arr[j][0];
                int sw2 = arr[j][1];

                if (
                    // 1) 둘 다 그대로
                        (Math.max(sh1, sh2) <= h && sw1 + sw2 <= w) ||
                                (sh1 + sh2 <= h && Math.max(sw1, sw2) <= w) ||

                                // 2) 2번 스티커만 회전 (sh2 ↔ sw2)
                                (Math.max(sh1, sw2) <= h && sw1 + sh2 <= w) ||
                                (sh1 + sw2 <= h && Math.max(sw1, sh2) <= w) ||

                                // 3) 1번 스티커만 회전 (sh1 ↔ sw1)
                                (Math.max(sw1, sh2) <= h && sh1 + sw2 <= w) ||
                                (sw1 + sh2 <= h && Math.max(sh1, sw2) <= w) ||

                                // 4) 둘 다 회전
                                (Math.max(sw1, sw2) <= h && sh1 + sh2 <= w) ||
                                (sw1 + sw2 <= h && Math.max(sh1, sh2) <= w)
                ) {
                    answer = Math.max(answer, sh1 * sw1 + sh2 * sw2);
                }
            }
        }

        System.out.println(answer);
    }
}