class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new LinkedList<>();
        backtrack(nums,new LinkedList<Integer>(),ans);
        return ans;
    }
    public void backtrack(int[] nums,List<Integer> curr,List<List<Integer>> ans ){
        if(curr.size()==nums.length){
            ans.add(new LinkedList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(curr.contains(nums[i])){
                continue;
            }
            curr.add(nums[i]);
            backtrack(nums,curr,ans);
            curr.remove(curr.size()-1);
        }
    }
}