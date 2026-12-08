class Solution {
    public int mySqrt(int x) {
      int l=1,high=x;
      int ans=1;
      if(x==0) return 0;
      while(l<=high){
        int mid=l+(high-l)/2;
        if((long)mid*mid<=x){
              ans=mid;
             l=mid+1;
        }else
        high=mid-1;
      }
      return ans;
    }
}