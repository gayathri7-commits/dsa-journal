class Solution {
    public double[] interest(double principal, double rate, double time) {
        double simpInt = principal * rate * time / 100.0;
        double compInt = principal * Math.pow((1.0 + rate/100.0),time) - principal;

        return new double[]{Math.round(simpInt*100.0)/100.0,Math.round(compInt*100.0)/100.0};
    }
}
