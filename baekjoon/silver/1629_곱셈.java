/*
 * [백준 silver] 곱셈
 * https://acmicpc.net/problem/1629
 */

// 그냥 제곱하면 시간 초과에 걸린다
// 그래서 2^(10) = 2^(5) * 2^(5)과 같이 지수를 절반한 것을 서로 곱하는 것을 이용한다
// 홀수 일 때 = 2^(11) = 2^(5) * 2^(5) * 2

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        long answer = pow(a, b, c);

        System.out.println(answer);
    }

    static long pow(int a, int b, int c){

        if(b == 0){
            return 1;
        }

        long half = pow(a, b/2, c);
        long r;

        if(b % 2 == 0){
            r = half * half % c;
        }

        else{
            r = half * half % c * a % c;
        }

        return r;
    }
}