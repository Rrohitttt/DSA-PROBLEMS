class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int l=0,r=0;
        Arrays.sort(g);
        Arrays.sort(s);
        int n=g.length;
        int m=s.length;
        while(l<n && r<m){
               if(s[r]>=g[l]){
                   l++;
               }
               r++;
        }
        return l;
    }
}