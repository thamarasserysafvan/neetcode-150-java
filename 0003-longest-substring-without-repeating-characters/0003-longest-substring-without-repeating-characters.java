class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] ind=new int[128];
        Arrays.fill(ind,-1);

        int l=0;
        int maxLen=0;

        for (int r=0;r<s.length();r++){
            char c= s.charAt(r);

            if(ind[c]>=l){
                l=ind[c]+1;
            }
            ind[c]=r;
            maxLen=Math.max(maxLen,r-l+1);
            }
        return maxLen;   
    
        }
        
    }