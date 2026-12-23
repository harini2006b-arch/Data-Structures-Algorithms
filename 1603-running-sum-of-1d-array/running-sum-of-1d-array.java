class Solution {
    public int[] runningSum(int[] nums) {
        int arr[]=new int[nums.length];
        int index=0;
        int sum=0;
        for(int num:nums){
            sum=sum+num;
            arr[index++]=sum;
        }
        return arr;
    }
}
