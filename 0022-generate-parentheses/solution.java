class Solution {
    private void backtrack(List<String> res, StringBuilder temp, int open, int close, int max){
        if(temp.length()==max*2){
            res.add(temp.toString());
            return;
        }
        if(open<max){
            temp.append("(");
            backtrack(res,temp,open+1,close,max);
            temp.deleteCharAt(temp.length()-1);
        }
        if(close<open){
            temp.append(")");
            backtrack(res,temp,open,close+1,max);
            temp.deleteCharAt(temp.length()-1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        backtrack(res, new StringBuilder(),0,0,n);
        return res;
    }
}
