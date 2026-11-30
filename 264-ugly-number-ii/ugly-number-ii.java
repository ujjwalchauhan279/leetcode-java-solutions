class Solution {
    int i;
    int j;
    int z;
    public int min(int a, int b, int c){
        int ans = Math.min(Math.min(a, b), c);

        if(a == ans) i++;
        if(b == ans) j++;
        if(c == ans) z++;

        return ans;
        
    }
    public int nthUglyNumber(int n) {
        int dp[] = new int[n+1];
        dp[1] = 1;
        i = 1;
        j = 1;
        z = 1;

        for(int k=2; k<n+1; k++){
            dp[k] = min(2*dp[i], 3*dp[j], 5*dp[z]);
        }

        return dp[n];
    }
}