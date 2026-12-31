class Solution {
    public int calculate(String s) {
        if(s==null||s.isEmpty()) return 0;
        int res=0;
        int lastnum=0;
        int currentnum=0;
        char operation='+';
        int n=s.length();
        for (int i=0;i<n;i++) {
            char c=s.charAt(i);
            if (Character.isDigit(c)) {
                currentnum=currentnum*10+(c-'0');
            }
            if ((!Character.isDigit(c)&&!Character.isWhitespace(c))||i==n-1) {
                if (operation=='+') {
                    res+=lastnum;
                    lastnum=currentnum;
                } else if (operation=='-') {
                    res+=lastnum;
                    lastnum=-currentnum;
                } else if (operation=='*') {
                    lastnum=lastnum*currentnum;
                } else if (operation=='/') {
                    lastnum=lastnum/currentnum;
                }
                operation=c;
                currentnum=0;
            }
        }
        res+=lastnum;
        return res;
    }
}
