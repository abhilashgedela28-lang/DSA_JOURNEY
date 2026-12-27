class Solution {
    Set<List<Integer>> ans;
    public List<List<Integer>> permuteUnique(int[] nums) {
        ans = new HashSet<>();
        List<Integer> sub = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        func(0,nums,sub,set);
        return new ArrayList<>(ans);
    }

    public void func(int n,int[] nums,List<Integer> list,Set<Integer> set){
        if(n >= nums.length){
            ans.add(new ArrayList<>(list));
            return ;
        }

        for(int i = 0;i<nums.length;i++){
            if(!set.contains(i)){
                list.add(nums[i]);
                set.add(i);
                func(n+1,nums,list,set);
                list.remove(list.size()-1);
                set.remove(i);
            }
        }
    }
}