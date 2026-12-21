import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        Map<String, Integer> words = new HashMap<>();
        
        String[] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int M = Integer.parseInt(input[1]);

        for(int i=0; i<N; i++){
            String word = br.readLine();
            if(word.length() < M) continue;

            words.put(word, words.getOrDefault(word, 0)+1);
        }

        List<String> list = new ArrayList<>(words.keySet());
        list.sort((a,b)->{
            // 1. 자주 나오는 단어
            int freq = Integer.compare(words.get(b), words.get(a));
            if(freq != 0 ) return freq;

            // 2. 길이가 긴 단어
            int len = Integer.compare(b.length(), a.length());
            if(len != 0) return len;
        
            // 3. 알파벳 사전 순
            return a.compareTo(b);
        });

        for(String word : list){
            sb.append(word).append("\n");
        }
        System.out.println(sb);
        
        
    }
}
