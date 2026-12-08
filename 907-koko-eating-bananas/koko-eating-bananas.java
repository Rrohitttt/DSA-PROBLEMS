class Solution {
     public long sumByD(int[] nums, int div) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] + div - 1) / div;
        }
        return sum;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = piles[0];
        for (int i = 1; i < piles.length; i++) {
            if (piles[i] > high) {
                high = piles[i];
            }
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sumByD(piles, mid) <=h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}