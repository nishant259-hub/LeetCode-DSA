class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // Step 1: Jab tak c pehle se set mein hai, left se shrink karo
            while (set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            // Step 2: c ko set mein add karo
            set.add(c);
            // Step 3: maxLen update karo
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}