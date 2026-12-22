class Solution {
    public int minDeletion(String s, int k) {
        int[] f=new int[26];
        for(char c:s.toCharArray()){
            f[c-'a']++;
        }
        Arrays.sort(f);
        int d=0;
        for(int i=0;i<26-k;i++){
            d+=f[i];
        }
        return d;
    }
}
