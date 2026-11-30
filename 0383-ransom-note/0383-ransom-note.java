class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        ArrayList<Character> AL=new ArrayList();
        for(char x:magazine.toCharArray()){
            AL.add(x);
        }
        for(char x:ransomNote.toCharArray()){
            if(AL.contains(x)) AL.remove(Character.valueOf(x));
            else return false;
        }
        return true;
    }
}