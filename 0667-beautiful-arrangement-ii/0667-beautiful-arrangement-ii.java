
class Solution {
    public int[] constructArray(int n, int k) {

        int[] ans = new int[n];

        int left = 1;
        int right = n;

        for (int i = 0; i < n; i++) {

            if (k > 0) {

                if (k % 2 == 1) {
                    ans[i] = left++;
                } else {
                    ans[i] = right--;
                }

                k--;

            } else {
                ans[i] = left++;
            }
        }

        return ans;
    }
}
