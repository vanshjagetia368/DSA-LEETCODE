class Solution {
    public String reverseByType(String s) {
        int n=s.length();
        char[] c=new char[n];
        HashMap<Integer,Integer> lettersmap=new HashMap<>();
        HashMap<Integer,Integer> specialsmap=new HashMap<>();
        StringBuilder letters=new StringBuilder();
        StringBuilder specials=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isLowerCase(ch)){
                lettersmap.put(letters.length(),i);
                letters.append(ch);
            }
            else{
                specialsmap.put(specials.length(),i);
                specials.append(ch);
            }
        }
        int lettersc=letters.length();
        int specialsc=specials.length();
        for(int i=0;i<lettersc;i++){
            int idx=lettersmap.get(i);
            c[idx]=letters.charAt(lettersc-1-i);
        }
        for(int i=0;i<specialsc;i++){
            int idx=specialsmap.get(i);
            c[idx]=specials.charAt(specialsc-1-i);
        }
        return new String(c);
    }
}