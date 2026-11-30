class Solution {
    public int countCharacters(String[] words, String chars) {
        int ans=0;
        ArrayList<Character> stored=new ArrayList();
        ArrayList<Character> used;
        for(char x:chars.toCharArray()) stored.add(x);
        for(String S:words){
            boolean condition=true;
            used=new ArrayList(stored);
            for(char x:S.toCharArray()){
                if(used.contains(x)) used.remove(Character.valueOf(x));
                else {condition=false; break;}
            }
            if(condition) ans+=S.length();
        }
        return ans;
    }
}