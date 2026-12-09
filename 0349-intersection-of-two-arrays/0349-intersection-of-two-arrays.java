class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>hs=new HashSet<>();
        HashSet<Integer>res=new HashSet<>();
        for(int s:nums1){
            hs.add(s);
        }
        for(int t:nums2){
            if(hs.contains(t)){
                res.add(t);
            }

        }
        int arr[] =new int[res.size()];
        int ind=0;
        for(int result:res){
            arr[ind++]=result;


        }
        return arr;

    }
}