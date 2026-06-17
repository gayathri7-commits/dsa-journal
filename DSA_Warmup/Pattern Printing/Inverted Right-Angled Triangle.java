class Solution {
    public List<String> invertedTriangle(int n) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=n;i>=1;i--) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<=i;j++) {
                sb.append("*");
            }
            list.add(sb.toString());
        }
        return list;
    }
}