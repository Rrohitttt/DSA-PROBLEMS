class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0],min=nums[0],m=nums[0],temp=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>0){
                    max=Math.max(nums[i],max*nums[i]);
                    min =Math.min(nums[i],min*nums[i]);
            }
            else if(nums[i]==0){
              max=min=0;
            }
            else{
                temp=max;
                max=Math.max(nums[i],min*nums[i]);
                min =Math.min(nums[i],temp*nums[i]);
            }
            m=Math.max(max,m);
        }
        return m;
    }
}