class Solution {
    public int secondHighest(String s) {
        int digit = -1;
        int max = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';

                if (num > digit) {
                    max = digit;
                    digit = num;
                } else if (num < digit && num > max) {
                    max = num;
                }
            }
        }
        return max;
    }
}
