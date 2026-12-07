/*
 * [백준 silver] 마인크래프트
 * https://acmicpc.net/problem/18111
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 땅의 크기
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];

        // 인벤토리
        int b = Integer.parseInt(st.nextToken());

        // 땅 정보 저장
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int min = 2000000000;
        int answer = 0;

        for(int i = 0; i <= 256; i++){
            int inv = b;
            int count = 0;

            for(int j = 0; j < n; j++){
                for(int k = 0; k < m; k++){

                    // 각 칸에서 빼거나 더해야하는 블록의 수
                    int num = map[j][k] - i;

                    // 블록을 깎아야 하면
                    if(num > 0){
                        count += num * 2;
                    }

                    // 블록을 쌓아야하면
                    else{
                        count -= num;
                    }

                    // 인벤토리의 블록 개수
                    inv += num;
                }
            }

            // 최소의 시간이 걸렸고(답이 여러개라면 땅의 높이가 높아야 하므로 등호 추가)
            // 인벤토리에 블록이 음수가 아니라면
            if(count <= min && inv >= 0){
                min = count;
                answer = i;
            }
        }

        System.out.println(min + " " + answer);
    }
}
