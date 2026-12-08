import java.util.*;

public class Solution {
    public static String main(String s) {
        Set<Character> set = new HashSet<>();

        int left = 0;
        int max = 0;
        int start = 0;

        for(int right=0; right<s.length(); right++){
            char c = s.charAt(right);

            while(set.contains(c)){
                set.remove(s.charAt(left++));
            }

            set.add(c);
            
            // 최대길이 갱신
            if((right-left+1) > max){
                max = right-left+1;
                start = left;
            }
        }

        return s.substring(start, start+max);
    }
}
