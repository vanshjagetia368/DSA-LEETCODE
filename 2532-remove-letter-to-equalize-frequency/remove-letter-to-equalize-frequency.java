class Solution {
    public boolean equalFrequency(String word) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:word.toCharArray()) map.put(ch,map.getOrDefault(ch,0)+1);
        for(char ch:map.keySet()){
            map.put(ch,map.get(ch)-1);
            if(allEqual(map)) return true;
            map.put(ch,map.get(ch)+1); 
        }
        return false;
    }
    public boolean allEqual(Map<Character,Integer> map){
        HashSet<Integer> set=new HashSet<>();
        for(int freq:map.values()) if(freq>0) set.add(freq);
        return set.size()==1;
    }
}