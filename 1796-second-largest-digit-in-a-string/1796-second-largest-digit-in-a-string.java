class Solution {
    public int secondHighest(String S) {
        int f = -1,s= -1;
        for(char c :S.toCharArray()){
            if(c >= '0' && c<= '9'){
                int d = c - '0';
                if(d>f){
                    
                    s=f;
                    f=d;
                }
                else if(d<f && d>s){
                    s=d;
                }
            }
        }
        return s;
    }
}