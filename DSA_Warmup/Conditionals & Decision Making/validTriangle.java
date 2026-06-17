class Solution {
    public boolean isValidTriangle(double a, double b, double c) {
        if(a+b>c && b+c>a && c+a>b)
        return true;

        return false;
        
    }
}