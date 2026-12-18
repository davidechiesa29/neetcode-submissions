class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;

        s = s.toLowerCase();

        if (s.length() == 0) return true;
        while (left < right) {
            while (left < s.length() && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (right >= 0 && !Character.isLetterOrDigit(s.charAt(right))) right--;

            if (left > s.length()-1 || right < 0) return true;
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
