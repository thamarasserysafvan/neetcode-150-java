class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            s2Count[s2.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == s2Count[i]) {
                matches++;
            }
        }

        int left = 0;
        for (int right = s1.length(); right < s2.length(); right++) {
            if (matches == 26) return true;

            // Add incoming right character
            int rightIdx = s2.charAt(right) - 'a';
            s2Count[rightIdx]++;
            if (s2Count[rightIdx] == s1Count[rightIdx]) matches++;
            else if (s2Count[rightIdx] - 1 == s1Count[rightIdx]) matches--;

            // Remove outgoing left character
            int leftIdx = s2.charAt(left) - 'a';
            s2Count[leftIdx]--;
            if (s2Count[leftIdx] == s1Count[leftIdx]) matches++;
            else if (s2Count[leftIdx] + 1 == s1Count[leftIdx]) matches--;

            left++;
        }

        return matches == 26;
    }
}