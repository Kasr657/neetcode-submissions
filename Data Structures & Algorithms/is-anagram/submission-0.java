class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> charCount = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            Integer currCount = charCount.get(s.charAt(i));
            if (currCount == null) currCount = 0;
            charCount.put(s.charAt(i), currCount + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            Integer currCount = charCount.get(t.charAt(i));
            if (currCount == null) currCount = 0;
            if (currCount == 0) return false;
            charCount.put(t.charAt(i), currCount - 1);
        }
        return true;
    }
}
