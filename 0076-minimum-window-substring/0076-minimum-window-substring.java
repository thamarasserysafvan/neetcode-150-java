class Solution {
    public String minWindow(String s, String t) {
        int[] idx1 = new int[128];
        int[] idx2 = new int[128];
        int left =0;
        int counter=0;
        int startIndex=0;
        int endIndex=0;
        int maxLen=Integer.MAX_VALUE;
        for(int i=0;i<t.length();i++){
            idx1[t.charAt(i)]++;
        }
        for(int right=0;right<s.length();right++){
            idx2[s.charAt(right)]++;
        
            if(idx1[s.charAt(right)]==idx2[s.charAt(right)])
            {
                
                counter=counter+idx2[s.charAt(right)];
              
            }

            if(counter==t.length()){
                while(left<=right && counter==t.length())
                {
                if((right-left+1)<maxLen){
                    startIndex=left;
                    endIndex=right;
                    
                }
                maxLen=Math.min(right-left+1,maxLen);
                 if(idx1[s.charAt(left)]==idx2[s.charAt(left)]){
                    counter=counter-idx2[s.charAt(left)];
                }
                idx2[s.charAt(left)]--;
              
                left++;
                }
            }
        }
        return (maxLen==Integer.MAX_VALUE)? "" : s.substring(startIndex,endIndex+1);
    }
}