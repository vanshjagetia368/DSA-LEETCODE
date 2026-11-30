class Solution {
    public int minElement(int[] nums) {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++) nums[i]=sum(nums[i]);
        for(int i:nums) min=Math.min(min,i);
        return min;    
    }
    public int sum(int n){
        int sum1=0;
        while(n>0){
            int digit=n%10;
            sum1+=digit;
            n/=10;
        }
        return sum1;
    }
}