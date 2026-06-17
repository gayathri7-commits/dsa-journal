class Solution {
    public List<String> pyramidOfStars(int n) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<=n-i;j++) {
                sb.append(" ");
            }
            for(int j=1;j<=2*i-1;j++) {
                sb.append("*");
            }
            list.add(sb.toString());
        }
        return list;
    }
}