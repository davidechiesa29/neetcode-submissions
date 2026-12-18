class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> seen = new HashSet<>();
        if (s.length() == 0) return 0;

        int left = 0;
        int right = 0;
        int max = right-left+1;
        while (right < s.length()){
            if (!seen.contains(s.charAt(right))){
                if (right-left+1 > max) max = right-left+1;
            }
            else {
                while (seen.contains(s.charAt(right))){
                    seen.remove(s.charAt(left));
                    left++;
                }
            }
            seen.add(s.charAt(right));
            right++;
        }
        return max;
    }
    
}
