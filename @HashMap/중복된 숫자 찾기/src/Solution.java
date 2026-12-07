import java.util.HashSet;
import java.util.Set;

public class Solution {
    public boolean solution(int[] arr) {
        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (!set.add(num)) {
                return true;
            }
        }

        return false;
    }
}
