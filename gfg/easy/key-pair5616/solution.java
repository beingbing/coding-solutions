import java.util.HashSet;
import java.util.Set;

class Solution {
    boolean twoSum(int[] a, int target) {
        Set<Integer> seen = new HashSet<>(a.length);

        for (int value : a) {
            if (seen.contains(target - value)) return true;
            seen.add(value);
        }

        return false;
    }
}