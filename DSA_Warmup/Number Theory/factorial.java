class Solution {
    public long factorial(int n) {
        long fact=1;
        for(long i=1;i<=n;i++) {
            fact*=i;
        }
        return fact;
    }
}
