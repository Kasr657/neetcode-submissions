class Solution {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;

        while (l < r) {
            while (l < r && !isAlphaNumeric(s.charAt(l))) { l++; }
            while (r > l && !isAlphaNumeric(s.charAt(r))) { r--; }
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++; r--;
        }
        return true;
    }

    private boolean isAlphaNumeric(char c) {
        int lowerCaseIdx = c - 'a';
        boolean isLowerCase = lowerCaseIdx >= 0 && lowerCaseIdx <= 25;
        int upperCaseIdx = c - 'A';
        boolean isUpperCase = upperCaseIdx >= 0 && upperCaseIdx <= 25;
        int numericIdx = c - '0';
        boolean isNumeric = numericIdx >= 0 && numericIdx <= 9;
        return (isLowerCase || isUpperCase || isNumeric);
    }
}
