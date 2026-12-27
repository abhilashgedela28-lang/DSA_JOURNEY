class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        func(0,nums,sub);
        return ans;
    }

    public void func(int n,int[] nums,List<Integer> list){
        if(n >= nums.length){
            ans.add(new ArrayList<>(list));
            return ;
        }

        for(int i = 0;i<nums.length;i++){
            if(list.indexOf(nums[i]) == -1){
                list.add(nums[i]);
                func(n+1,nums,list);
                list.remove(list.size()-1);
            }
        }
    }
}