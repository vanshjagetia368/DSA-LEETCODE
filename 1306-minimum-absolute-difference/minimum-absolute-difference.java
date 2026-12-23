class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr);
        int min=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            int curr=arr[i]-arr[i-1];
            if(curr<min){
                min=curr;
                ans.clear(); 
                ans.add(Arrays.asList(arr[i-1],arr[i]));
            } 
            else if(curr==min) ans.add(Arrays.asList(arr[i-1],arr[i]));
        }
        
        return ans;
    }
}
