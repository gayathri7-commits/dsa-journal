class Solution {
    public List<String> rightAngledTriangle(int n) {
        ArrayList<String> list=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<=n;i++) {
            sb.append("*");
            list.add(sb.toString());
        }
        return list;
    }
}