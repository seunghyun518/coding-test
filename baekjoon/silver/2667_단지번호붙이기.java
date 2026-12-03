/*
 * [백준 silver] 단지번호붙이기
 * https://acmicpc.net/problem/2667
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];
        boolean[][] visited = new boolean[n][n];

        int[] dx = new int[] {1, -1, 0, 0};
        int[] dy = new int[] {0, 0, 1, -1};
        ArrayList<Integer> answer = new ArrayList<>();

        // 모든 집 배열에 넣기
        for(int i = 0; i < n; i++){
            String str = br.readLine();

            for(int j = 0; j < n; j++){
                arr[i][j] = str.charAt(j) - '0';
            }
        }

        // 모든 집 순회
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){

                // 집이 없거나 이미 방문했다면 넘어가기
                if(arr[i][j] == 0 || visited[i][j]){
                    continue;
                }

                // 집이 있고 방문을 안했다면
                else{
                    int count = 0;
                    Queue<int[]> q = new LinkedList<>();

                    q.offer(new int[] {i, j});
                    visited[i][j] = true;

                    while(!q.isEmpty()){
                        int[] now = q.poll();
                        count++;

                        // 4방향 탐색
                        for(int k = 0; k < 4; k++){
                            int nextX = now[0] + dx[k];
                            int nextY = now[1] + dy[k];

                            // 다음 위치가 지도를 벗어나면 통과
                            if(nextX < 0 || nextX >= n || nextY < 0 || nextY >= n || visited[nextX][nextY]){
                                continue;
                            }

                            // 지도를 벗어나지 않고, 집이라면
                            else if(arr[nextX][nextY] == 1){
                                q.offer(new int[] {nextX, nextY});
                                visited[nextX][nextY] = true;
                            }
                        }
                    }
                    answer.add(count);
                }
            }
        }

        answer.sort(null);

        System.out.println(answer.size());

        for(int i = 0; i < answer.size(); i++){
            System.out.println(answer.get(i));
        }
    }
}