class Solution {
    public int[] multiplicationTable(int n) {
        int a[]=new int[10];
        for(int i=1;i<=10;i++) {
            a[i-1]=n*i;
        }
        return a;
    }
}