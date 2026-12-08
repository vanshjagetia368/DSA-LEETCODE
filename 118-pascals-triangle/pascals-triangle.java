class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        int[][] arr=new int[numRows][numRows];
        for(int i=0;i<numRows;i++){
            arr[i][0]=1;
            //exclude zeros;
            for(int j=1;j<=i;j++) arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
        }
        // for(int[] row:arr){
        //    List<Integer> rows=new ArrayList<>();
        //    for(int nums:row) rows.add(nums);
        //    ans.add(rows);
        // }
        for(int i=0;i<numRows;i++){
            List<Integer> rows=new ArrayList<>();
            for(int j=0;j<=i;j++) rows.add(arr[i][j]);
            ans.add(rows);
        }
        return ans;
    }
}