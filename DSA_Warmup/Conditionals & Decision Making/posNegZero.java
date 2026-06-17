class Solution {
    public String classify(int n) {
        if(n>0)
        return "Positive";
        else if(n<0)
        return "Negative";
    
        return "Zero";
    }
}