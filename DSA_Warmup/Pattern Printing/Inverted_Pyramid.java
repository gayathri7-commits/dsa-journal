class Solution {
    public List<String> invertedPyramid(int n) {
        ArrayList<String>list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<i;j++) {
                sb.append(" ");
            }
            for(int j=1;j<=2*(n-i)+1;j++) {
                sb.append("*");
            }
            
            list.add(sb.toString());
        }
        return list;
    }
}