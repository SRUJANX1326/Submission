class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> HM=new HashMap();
        for(int x:arr){
            if(HM.keySet().contains(x)){
                HM.put(x,HM.get(x)+1);
            }else{
                HM.put(x,1);
            }
        }
        HashSet<Integer> HS=new HashSet();
        for(Integer x:HM.keySet()){
            if(HS.contains(HM.get(x))) return false;
            else HS.add(HM.get(x));
        }
        return true;
    }
}