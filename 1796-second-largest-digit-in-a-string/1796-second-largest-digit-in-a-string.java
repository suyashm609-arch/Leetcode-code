class Solution {
    public int secondHighest(String s) {
        int c=0;
        for(int i=9;i>=0;i--){
            if(s.contains(""+i)){
                c++;
            }
            if(c==2) return i;
        }
        return -1;
    }
}