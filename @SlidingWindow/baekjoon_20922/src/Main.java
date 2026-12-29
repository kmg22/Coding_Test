import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int K = Integer.parseInt(input[1]);

        int[] cnt = new int[100_001];
        Queue<Integer> queue = new ArrayDeque<>();

        int result = 0;

        input = br.readLine().split(" ");
        for(int i=0; i<N; i++){
            int num = Integer.parseInt(input[i]);
            queue.offer(num);
            cnt[num]++;
            
            while(cnt[num] > K){
                cnt[queue.poll()]--;
            }

            result = Math.max(result, queue.size());
        }
       
        System.out.println(result);
    }
}
