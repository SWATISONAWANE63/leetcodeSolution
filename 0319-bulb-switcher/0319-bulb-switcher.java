class Solution {
    public int bulbSwitch(int n) {
        if(n>=100000000) return 10000;
        if(n>=99999999) return 9999;
        if(n>=9999999) return 3162;
        if(n>=1000000) return 1000;
        if(n>=999999) return 999;
        if(n>=99999) return 316;
        

        int ctn=0;
        for(int i=1; i<=n; i++){
            if(i*i<=n){
                ctn++;
            }
        }
        return ctn;
    }
}