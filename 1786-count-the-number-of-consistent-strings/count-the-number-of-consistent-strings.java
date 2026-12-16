class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
      int count=0;
      for(String s:words) if(check(s,allowed)) count++;
      return count;
    }
    public boolean check(String s,String allowed){
        boolean ok=true;
        for(char c:s.toCharArray()) if(allowed.indexOf(c)==-1) ok=false;
        return ok;
    }
}