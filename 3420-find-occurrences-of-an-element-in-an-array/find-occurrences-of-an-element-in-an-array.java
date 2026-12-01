class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int n=nums.length;
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++) map.computeIfAbsent(nums[i],k->new ArrayList<>()).add(i);
        List<Integer> arr=map.getOrDefault(x,new ArrayList<>());
        int q=queries.length;
        int[] ans=new int[q];
        for(int i=0;i<q;i++){
            int a=queries[i];
            if(a>arr.size()) ans[i]=-1;
            else ans[i]=arr.get(a-1);
        }
        return ans;
    }
}