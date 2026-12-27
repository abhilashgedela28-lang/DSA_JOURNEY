class Solution {
    Set<List<Integer>> ans;

    public List<List<Integer>> findSubsequences(int[] nums) {
        ans = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        func(nums.length - 1, nums, list);
        return new ArrayList<>(ans);
    }

    public void func(int ind, int[] nums, List<Integer> list) {
        if (ind < 0) {
            if (list.size() >= 2) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        if (list.isEmpty()) {
            list.add(0, nums[ind]);
            func(ind - 1, nums, list);
            list.remove(0);
            func(ind - 1, nums, list);
        } else {
            if (nums[ind] <= list.get(0)) {
                list.add(0, nums[ind]);
                func(ind - 1, nums, list);
                list.remove(0); 
            }
            func(ind - 1, nums, list);
        }
    }
}