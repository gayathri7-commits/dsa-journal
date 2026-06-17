class Solution {
    public int lcm(int a, int b) {
        return (a*b)/gcd(a,b);
    }
    public int gcd(int a, int b) {
        while(a!=0 && b!=0) {
            if(a>b) 
                a=a%b;
            else 
                b=b%a;
        }
        if(a!=0)
            return a;
        return b;
    }
}