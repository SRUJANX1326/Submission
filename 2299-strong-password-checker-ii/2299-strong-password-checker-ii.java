class Solution {
    public boolean strongPasswordCheckerII(String password) {
        if(password.length()<8) return false;
        for(int i=0;i<password.length()-1;i++){
            if(password.charAt(i)==password.charAt(i+1)) return false;
        }
        boolean ans=password.matches(".*[a-z].*")&&password.matches(".*[A-Z].*")&&password.matches(".*[0-9].*")&&password.matches(".*[^a-zA-Z0-9].*");
        return ans;
        
    }
}