/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int[] findMode(TreeNode root) {
        //traverse and add all the elements in an array than use a hasmap and traverse in it via get or default and than find the max one 
        HashMap<Integer,Integer> map=new HashMap<>();
        traverse(root,map);
        int max=Integer.MIN_VALUE;
        for(int freq:map.values()) max=Math.max(max,freq);
        ArrayList<Integer> mode=new ArrayList<>();
        for(int i:map.keySet()) if(map.get(i)==max) mode.add(i);
        int[] ans=new int[mode.size()];
        for(int i=0;i<mode.size();i++) ans[i]=mode.get(i);
        return ans;
    }
    public void traverse(TreeNode root,HashMap<Integer,Integer> map){
        if(root==null) return;
        map.put(root.val,map.getOrDefault(root.val,0)+1);
        traverse(root.left,map);
        traverse(root.right,map);
    }
}