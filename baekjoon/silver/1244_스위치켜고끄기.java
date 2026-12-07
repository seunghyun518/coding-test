/*
 * [백준 silver] 스위치 켜고 끄기
 * https://acmicpc.net/problem/1244
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        // 스위치의 개수
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n + 1];

        // 스위치의 상태
        st = new StringTokenizer(br.readLine());
        for(int i = 1; i <= n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 학생의 수
        int m = Integer.parseInt(br.readLine());

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());

            int sex = Integer.parseInt(st.nextToken());

            // 남학생일 때
            if(sex == 1){
                int num = Integer.parseInt(st.nextToken());
                int idx = num;
                while(idx <= n){
                    if(arr[idx] == 1){
                        arr[idx] = 0;
                        idx += num;
                    }
                    else{
                        arr[idx] = 1;
                        idx += num;
                    }
                }
            }

            // 여학생일 때
            else{
                int num = Integer.parseInt(st.nextToken());

                if(arr[num] == 1){
                    arr[num] = 0;
                }
                else{
                    arr[num] = 1;
                }

                int minIdx = num - 1;
                int maxIdx = num + 1;

                // 좌, 우가 1 ~ n을 벗어나지 않아야 함, 좌, 우의 스위치 상태가 같아야 함
                while((minIdx >= 1) && (maxIdx <= n)  && (arr[minIdx] == arr[maxIdx])){
                    if(arr[minIdx] == 1){
                        arr[minIdx] = 0;
                        arr[maxIdx] = 0;
                    }
                    else{
                        arr[minIdx] = 1;
                        arr[maxIdx] = 1;
                    }
                    minIdx -= 1;
                    maxIdx += 1;
                }
            }
        }

        for(int i = 1; i <= n; i++){
            System.out.print(arr[i] + " ");
            if((i % 20) == 0){
                System.out.println("");
            }
        }
    }
}