class Solution {
    public int minimumSum(int num) {
        ArrayList<Integer> AL=new ArrayList();
        while(num>0){
            AL.add(num%10);
            num=num/10;
        }
        Collections.sort(AL);
        int one=Integer.parseInt(Integer.toString(AL.get(0))+Integer.toString(AL.get(2)));
        int two=Integer.parseInt(Integer.toString(AL.get(1))+Integer.toString(AL.get(3)));
        return one+two;
    }
}