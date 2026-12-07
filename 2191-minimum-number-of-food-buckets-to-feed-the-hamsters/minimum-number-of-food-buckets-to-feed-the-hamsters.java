class Solution {
    public int minimumBuckets(String s) {
        int ans=0;
        int n=s.length();
        if(n==1){
            if(s.charAt(0)=='H')return -1;
            return 0;
        }
        if((s.charAt(0)=='H' && s.charAt(1)=='H') || (s.charAt(n-2)=='H' && s.charAt(n-1)=='H'))return -1;  
        int last=-1;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='.')continue;
            if(i-1>=0 && last==i-1){
                continue;
            }
            if(i+1<n && s.charAt(i+1)=='.'){
                ans++;
                last=i+1;
            }else if(i-1>=0 && s.charAt(i-1)=='.'){
                ans++;
                last=i-1;
            }else return -1;
        }
        return ans;
    }
}