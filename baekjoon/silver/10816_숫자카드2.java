/*
 * [백준 silver] 숫자 카드 2
 * https://acmicpc.net/problem/10816
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        HashMap<Integer, Integer> hm = new HashMap<>();

        // 상근이의 숫자 카드 입력받기
        int n = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < n; i++){
            int num = Integer.parseInt(st.nextToken());
            int count = hm.getOrDefault(num, 0);
            hm.put(num, count + 1);
        }

        // 몇개 가지고 있는지 구할 숫자 입력받기
        int m = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());

        // 숫자 하나씩 검사 시작
        for(int i = 0; i < m; i++){
            int num = Integer.parseInt(st.nextToken());
            int answer = hm.getOrDefault(num, 0);

            System.out.print(answer + " ");
        }
    }
}