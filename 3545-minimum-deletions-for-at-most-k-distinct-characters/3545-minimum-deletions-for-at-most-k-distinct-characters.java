
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Store non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // If distinct characters are already <= k
        if (list.size() <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        // Remove characters with minimum frequency
        while (distinct > k) {
            deletions += list.get(0);
            list.remove(0);
            distinct--;
        }

        return deletions;
    }
}
