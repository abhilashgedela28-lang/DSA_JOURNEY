class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> combine(int n, int k) {
        ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        int[] arr = new int[n];
        for(int i = 1;i<=n;i++){
            arr[i-1] = i;
        }
        func(0,k,arr,sub);
        return ans;
    }

    public void func(int n,int k,int[] arr,List<Integer> list){
        if(k==0){
            ans.add(new ArrayList<>(list));
            return ;
        }
        if(n>= arr.length){
            return ;
        }
        list.add(arr[n]);
        func(n+1,k-1,arr,list);
        list.remove(list.size()-1);
        func(n+1,k,arr,list);
    }
}