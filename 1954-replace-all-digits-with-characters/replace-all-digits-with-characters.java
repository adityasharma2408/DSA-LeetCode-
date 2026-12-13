class Solution {
    public String replaceDigits(String s) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                int digit = ch - '0';

                char newChar = (char)(s.charAt(i - 1) + digit);

                ans.append(newChar);

            } else {

                ans.append(ch);
            }
        }

        return ans.toString();
    }
}