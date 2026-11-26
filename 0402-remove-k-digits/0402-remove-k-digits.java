
class Solution {
    public String removeKdigits(String num, int k) {

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            char digit = num.charAt(i);

            while (k > 0 &&
                   stack.length() > 0 &&
                   stack.charAt(stack.length() - 1) > digit) {

                stack.deleteCharAt(stack.length() - 1);
                k--;
            }

            stack.append(digit);
        }

        // If k digits are still remaining
        stack.setLength(stack.length() - k);

        // Remove leading zeroes
        int index = 0;

        while (index < stack.length() &&
               stack.charAt(index) == '0') {
            index++;
        }

        String result = stack.substring(index);

        // If result is empty, return 0
        return result.isEmpty() ? "0" : result;
    }
}
