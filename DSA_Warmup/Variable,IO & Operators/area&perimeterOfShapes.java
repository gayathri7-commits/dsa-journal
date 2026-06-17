class Solution {
    public double[] areaAndPerimeter(String shape, double[] dims) {
        double area=0.0,perimeter=0.0;
        if(shape.equals("rectangle")) {
            area=dims[0]*dims[1];
            perimeter=2*(dims[0]+dims[1]);
        } else if(shape.equals("square")) {
            area=dims[0]*dims[0];
            perimeter=4*dims[0];
        } else if(shape.equals("circle")) {
            area=3.14159*dims[0]*dims[0];
            perimeter=2*3.14159*dims[0];
        } else if(shape.equals("triangle")) {
            double s=(dims[0]+dims[1]+dims[2])/2;
            area=Math.sqrt(s * (s - dims[0]) * (s - dims[1]) * (s - dims[2]));
            perimeter=dims[0]+dims[1]+dims[2];
        }
        return new double[]{Math.round(area*100.0)/100.0,Math.round(perimeter*100.0)/100.0};
    }
}