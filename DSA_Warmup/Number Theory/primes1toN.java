class Solution {
    public int[] primesUpTo(int n) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=2;i<=n;i++) {
            if(prime(i)) {
                list.add(i);
            }
        }
        int a[]=new int[list.size()];
        for(int i=0;i<list.size();i++) {
            a[i]=list.get(i);
        }
        return a;
    }
    public boolean prime(int n) {
        if(n<=1)
        return false;
        for(int i=2;i<n;i++) {
            if(n%i==0)
            return false;
        }
        return true;
    }
}

