import java.io.*;
import java.util.*;

public class pointer {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] arr = new int[N]; // 전체 수열
        int[] cnt = new int[100001];

        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int result = 0;

        for(int right=0; right<N; right++){
            cnt[arr[right]]++;

            while(cnt[arr[right]] > K){
                cnt[arr[left]]--;
                left++;
            }

            result = Math.max(result, right-left+1);
        }

        System.out.println(result);
    }
}