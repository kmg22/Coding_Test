import java.util.*;
import java.io.*;

public class Main {
    private static final char[] DNA = {'A', 'C', 'G', 'T'};
    private static int[] minimum = new int[4];
    private static int[] cnt = new int[128];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] input = br.readLine().split(" ");
        int S = Integer.parseInt(input[0]);
        int P = Integer.parseInt(input[1]);

        String dnaStr = br.readLine();

        input = br.readLine().split(" ");
        for (int i = 0; i < 4; i++) {
            minimum[i] = Integer.parseInt(input[i]);
        }

        int answer = 0;

        // 최초 윈도우 생성
        for (int i = 0; i < P; i++) {
            cnt[dnaStr.charAt(i)]++;
        }

        if (valid()) answer++;

        // 슬라이딩 윈도우
        for (int i = P; i < S; i++) {
            cnt[dnaStr.charAt(i - P)]--;
            cnt[dnaStr.charAt(i)]++;

            if (valid()) answer++;
        }

        System.out.println(answer);
    }

    static boolean valid() {
        for (int i = 0; i < 4; i++) {
            if (cnt[DNA[i]] < minimum[i]) {
                return false;
            }
        }
        return true;
    }
}