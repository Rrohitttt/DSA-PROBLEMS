class Solution {
    public int findMin(int[] nums) {
        int low=0,right=nums.length-1;
        int ans=Integer.MAX_VALUE;
        while(low<=right){
          int mid=(low+right)/2;
          if(nums[low]<=nums[mid]){
            ans=Math.min(ans,nums[low]);
            low=mid+1;
          }else{
            ans=Math.min(ans,nums[mid]);
            right=mid-1;
          }
        }
        return ans;
    }
}