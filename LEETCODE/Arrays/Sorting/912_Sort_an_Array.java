class Solution {
    public int[] sortArray(int[] nums) {
        merger(0,nums.length-1,nums);
        return nums;
    }

    public void merger(int left,int right,int[] arr){
        if(left < right){
            int mid = left + (right - left)/2;
            merger(left,mid,arr);
            merger(mid+1,right,arr);
            merge(left,mid,right,arr);
        }
    }

    public void merge(int left,int mid,int right,int[] arr){
        int[] temp = new int[right-left+1];

        int l = left;
        int r = mid+1;
        int i = 0;
        while(l <= mid || r <= right){
            if(l > mid){
                temp[i++] = arr[r++];
                continue;
            }
            if(r > right){
                temp[i++] = arr[l++];
                continue;
            }
            if(arr[l] > arr[r]){
                temp[i++] = arr[r++];
            }
            else{
                temp[i++] = arr[l++];
            }
        }
        for(int ind = left; ind <= right;ind++){
            arr[ind] = temp[ind-left];
        }
    }
}