class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;
        int leftmax=height[0];
        int rightmax=height[right];
        int totalWater=0;
        
        while(left<right){
            if(leftmax<rightmax){
                left++;
                leftmax=Math.max(leftmax,height[left]);
                totalWater= totalWater+leftmax-height[left];
            }
            else{
                right--;
                rightmax=Math.max(rightmax,height[right]);
                totalWater=totalWater+rightmax-height[right];

            }
        }
        return totalWater;
    }
}