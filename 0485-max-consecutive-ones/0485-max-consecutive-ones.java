class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int curcount=0;
        int maxcount=0;
        for(int num:nums){
            if(num==1){
                curcount++;
                maxcount=Math.max(maxcount,curcount);
            }
            else{
                curcount=0;
            }
        }
        return maxcount;
    }
}