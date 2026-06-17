class Solution {
    public List<String> mirrorNumberPattern(int n) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int j=1;j<=i;j++) {
                sb.append(j);
            }
            for(int j=i-1;j>=1;j--) {
                sb.append(j);
            }
            list.add(sb.toString());
        }
        return list;
    }
}