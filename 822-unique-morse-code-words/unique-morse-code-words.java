class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] arr={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        ArrayList<String> list=new ArrayList<>();
        for(String s:words) list.add(add(s,arr));
        HashSet<String> set=new HashSet<>();
        for(String s:list) set.add(s);
        return set.size();
    }
    public String add(String s,String[] arr){
        String ans="";
        for(int i=0;i<s.length();i++) ans+=arr[s.charAt(i)-'a'];
        return ans;
    }
}