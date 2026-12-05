class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int i=0;
        while(i<n){
          for(int j=i+1;j<n;j++){
            if(nums[i]+nums[j]==target){
                return new int[]{i,j};
            }
        }
            i++;
        }  
         return new int[]{};   
    }
}