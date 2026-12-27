import java.io.*;
import java.util.*;

public class Main {
    private static int[][] state; // 1 : 익은 토마토 | 0 : 익지 않은 토마토 | -1 : 존재 x

    private static int N;
    private static int M;

    private static int[] dr = {-1, 0, 0, 1};
    private static int[] dc = {0, -1, 1, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String[] input = br.readLine().split(" ");
        M = Integer.parseInt(input[0]); // 가로
        N = Integer.parseInt(input[1]); // 세로

        state = new int[N][M];

        for(int i=0; i<N; i++){
            input = br.readLine().split(" ");
            for(int j=0; j<M; j++){
                state[i][j] = Integer.parseInt(input[j]);
            }
        }

        if(allRipened()){
            System.out.println("0");
            return;
        }

        int date = propagation();
        int result = allRipened() ? date : -1;

        System.out.println(result);

    }

    static boolean allRipened(){
        for(int[] line : state){
            for(int tomato : line){
                if(tomato == 0) return false;
            }
        }
        return true;
    }

    static int propagation(){
        Queue<int[]> ripened = new ArrayDeque<>();

        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                if(state[i][j] == 1){
                    ripened.offer(new int[]{i, j, 0}); // 좌표(i,j) | 번식 n회차
                }
            }
        }

        int days = 0;
        while(!ripened.isEmpty()){
            int[] curr = ripened.poll();
            days = curr[2];
            
            for(int i=0; i<4; i++){
                int nextR = curr[0] + dr[i];
                int nextC = curr[1] + dc[i];

                if(nextR<0 || nextR>=N || nextC<0 || nextC>=M) continue;
                if(state[nextR][nextC]!=0) continue;

                ripened.offer(new int[] {nextR, nextC, curr[2]+1});
                state[nextR][nextC] = 1;
            }
        }

        return days;
    }
}
