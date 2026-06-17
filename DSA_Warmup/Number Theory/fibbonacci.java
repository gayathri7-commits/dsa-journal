class Solution {
    public int[] fibonacci(int n) {
        ArrayList<Integer> list=new ArrayList<>();
        int first=0,second=1;
        for(int i=1;i<=n;i++) {
            list.add(first);
            int third=first+second;
            first=second;
            second=third;
        }
        int a[]=new int[list.size()];
        for(int i=0;i<list.size();i++) {
            a[i]=list.get(i);
        }
        return a;
    }
}
