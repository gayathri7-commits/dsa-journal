class Solution {
    public List<String> hollowTriangle(int n) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<=i;j++) {
                if(i==1 || i==n || j==1 || j==i) {
                    sb.append("*");
                } else {
                    sb.append(" ");
                }
            }
            list.add(sb.toString());
        }
        return list;
    }
}