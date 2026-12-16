class Solution {
    private void backtrack(int[] candidates, int rem, int start, List<Integer> temp, List<List<Integer>> res){
        if(rem==0){
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=start;i<candidates.length;i++){
            if(candidates[i]>rem){
                break;
            }
            temp.add(candidates[i]);
            backtrack(candidates,rem-candidates[i],i,temp,res);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,0,new ArrayList<>(),res);
        return res;
    }
}
