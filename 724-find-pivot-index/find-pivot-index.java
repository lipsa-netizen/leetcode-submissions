class Solution {
    public int pivotIndex(int[] nums) {
        if(nums.length==0) return -1;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        int pref=0,suff=sum;
        for(int i=0;i<nums.length;i++){
            suff-=nums[i];
            if(pref==suff) return i;
            pref+=nums[i];
        }
        return -1;
    }
}