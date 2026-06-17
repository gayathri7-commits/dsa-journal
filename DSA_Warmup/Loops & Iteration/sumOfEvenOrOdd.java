class Solution {
    public int sumByParity(int n, String parity) {
        int sum=0;
        if(parity.equals("even")) {
            for(int i=2;i<=n;i+=2) {
                sum+=i;
            }
        } else {
            for(int i=1;i<=n;i+=2) {
                    sum+=i;
            }
        }
        return sum;
    }
}