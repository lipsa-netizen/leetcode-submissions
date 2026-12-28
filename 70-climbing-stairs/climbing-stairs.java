class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        
        int prevS = 1; 
        int prevf = 2;
        
        for (int i = 3; i <= n; i++) {
            int current = prevf + prevS;
            prevS = prevf;
            prevf = current;
        }
        
        return prevf;
    }
}
