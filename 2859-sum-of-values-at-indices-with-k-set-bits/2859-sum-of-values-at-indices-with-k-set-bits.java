class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        //we need to check the bit count for an index
        int ans=0;
        for(int i=0;i<nums.size();i++){
            String st=Integer.toBinaryString(i);
            int a=countbits(st);
            if(a==k) ans+=nums.get(i);
        }
        return ans;
    }
    public int countbits(String s){
        int sum=0;
        for(char ch:s.toCharArray()) if(ch=='1') sum++;
        return sum;
    }
}