class Solution {
    public int secondHighest(String s) {
        int frist = -1;
        int second = -1;
        for(int i = 0; i<s.length(); i++){
            char x = s.charAt(i);
            if (x >= '0' && x <= '9'){
                int d = x-'0';
                if(frist<d){
                     second = frist;
                     frist = d;

                }else if(d<frist && d > second){
                     second = d;
                }
            }
        }
        return second;
    }
}