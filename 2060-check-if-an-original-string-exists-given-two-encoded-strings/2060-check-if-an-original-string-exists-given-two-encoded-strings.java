
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0, new HashSet<>());
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff,
                        Set<String> visited) {

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j,
                       diff + num, visited)) {
                    return true;
                }
            }
        }

        // Digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1,
                       diff - num, visited)) {
                    return true;
                }
            }
        }

        // s1 has extra wildcard characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            return dfs(s1, s2, i, j + 1,
                       diff - 1, visited);
        }

        // s2 has extra wildcard characters
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            return dfs(s1, s2, i + 1, j,
                       diff + 1, visited);
        }

        // Match two actual letters
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            return dfs(s1, s2, i + 1, j + 1,
                       0, visited);
        }

        return false;
    }
}
