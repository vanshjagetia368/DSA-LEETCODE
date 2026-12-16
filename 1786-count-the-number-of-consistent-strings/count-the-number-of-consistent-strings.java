class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
    //   int count=0;
    //   for(String s:words) if(check(s,allowed)) count++;
    //   return count;
    // }
    // public boolean check(String s,String allowed){
    //     boolean ok=true;
    //     for(char c:s.toCharArray()) if(allowed.indexOf(c)==-1) ok=false;
    //     return ok;
    //we can make it more optimised with the use of a boolean array
    boolean[] arr=new boolean[26];
    int count=0;
    for(int i=0;i<allowed.length();i++) arr[allowed.charAt(i)-'a']=true;
    for(String s:words) if(check(s,arr)) count++;
    return count;
    }
    public boolean check(String s,boolean[] arr){
        boolean ok=true;
        for(int i=0;i<s.length();i++) if(!arr[s.charAt(i)-'a']) return false;
        return true;
    }
}