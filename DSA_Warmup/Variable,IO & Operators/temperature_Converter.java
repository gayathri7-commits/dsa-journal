class Solution {
    public double convert(double temp, String scale) {
        if (scale.equals("C")) {
            double F = temp * 9 / 5 + 32;
            return Math.round(F * 100.0) / 100.0;
        }
        double C = (temp - 32) * 5 / 9;
        return Math.round(C * 100.0) / 100.0;
    }
}

//to round the result to 2 decimal places -  Math.round(F * 100.0) / 100.0
// c=37.7777
// round(c*100)=3777
// 3777/100=37.77