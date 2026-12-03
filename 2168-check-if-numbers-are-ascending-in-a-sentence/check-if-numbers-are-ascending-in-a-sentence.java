class Solution {
    public boolean areNumbersAscending(String s) {
        int prev=0;
        String[] str=s.split(" ");
        for(String st:str){
            if(Character.isDigit(st.charAt(0))){
                int curr=Integer.parseInt(st);
                if(curr<=prev) return false;
                prev=curr;
            }
        }
        return true;
    }
}