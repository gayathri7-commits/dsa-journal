class Solution {
    public List<String> butterflyPattern(int n) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            list.add("*".repeat(i)+" ".repeat(2*(n-i))+"*".repeat(i));
        }
        for(int i=n-1;i>=1;i--) {
           list.add("*".repeat(i)+" ".repeat(2*(n-i))+"*".repeat(i));
        }
        return list;
    }
    // public String build(int i,int n) {
    //     StringBuilder sb=new StringBuilder();
    //         for(int j=1;j<=i;j++) {
    //             sb.append("*");
    //         }
    //         for(int j=1;j<=2*(n-i);j++) {
    //             sb.append(" ");
    //         }
    //         for(int j=1;j<=i;j++) {
    //             sb.append("*");
    //         }
    //     return sb.toString();
    // }
}
