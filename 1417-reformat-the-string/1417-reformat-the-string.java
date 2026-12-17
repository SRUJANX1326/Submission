class Solution {
    public String reformat(String s) {
        ArrayList<Character> one = new ArrayList();
        ArrayList<Character> two = new ArrayList();
        for (char x : s.toCharArray()) {
            if (Character.isLetter(x))
                one.add(x);
            else
                two.add(x);
        }
        int m = one.size();
        int n = two.size();
        if (m == n || m + 1 == n || n + 1 == m) {
            String ans = "";
            int i = 0;
            if (m == n || m == n+1){
                while (i < m && i < n) {
                    ans += one.get(i);
                    ans += two.get(i);
                    i++;
                }
            try {
                ans += one.get(i);

                return ans;
            } catch (Exception E) {
                try {
                    ans += two.get(i);
                } catch (Exception E1) {
                }
                return ans;
            }
        } else if(m+1==n){
            
            while (i < m && i < n) {
                ans += two.get(i);
                ans += one.get(i);

                i++;
            }
            try {
                ans += one.get(i);

                return ans;
            } catch (Exception E) {
                try {
                    ans += two.get(i);
                } catch (Exception E1) {
                }
                return ans;
            }
        }
        
    }
    return "";
}}
