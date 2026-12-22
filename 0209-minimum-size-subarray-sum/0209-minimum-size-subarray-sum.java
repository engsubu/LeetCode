class Solution {
    public int minSubArrayLen(int target, int[] nums) {
      int l=0;
      int n=nums.length;
      int minl=Integer.MAX_VALUE;
      int sum=0;
      for(int r=0;r<n;r++){
         sum+= nums[r];
        while(sum>=target){
             minl=Math.min(minl,r-l+1);
             sum-=nums[l];
             l++;
        }
      }  
      return minl==Integer.MAX_VALUE?0:minl;
    }
}