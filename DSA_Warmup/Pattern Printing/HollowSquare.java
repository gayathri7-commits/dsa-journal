class Solution {
    public List<String> hollowSquare(int n) {
        ArrayList<String>list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<=n;j++) {
                if(i==n || i==1 || j==1 || j==n) {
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