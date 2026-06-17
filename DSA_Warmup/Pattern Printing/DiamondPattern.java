class Solution {
    public List<String> diamondPattern(int n) {
        ArrayList<String>list=new ArrayList<>();
        for(int i=1;i<=n;i++) {
            list.add(" ".repeat(n-i)+"*".repeat(2*i-1));
        }
        for(int i=n-1;i>=1;i--) {
            list.add(" ".repeat(n-i)+"*".repeat(2*i-1));
        }
       
             
        return list;
    }
}

