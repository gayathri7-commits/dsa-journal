class Solution {
    public int absoluteValue(int n) {
        if(n<0) {
            n=n+(-2*n);
        }
        return n;
    }
}