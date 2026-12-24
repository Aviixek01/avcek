
class Solution {
    public int[] sortArray(int[] nums) {
       int n = nums.length-1;

       mergesort(nums , 0 , nums.length-1);
       return nums;
     }
     public void mergesort(int nums[]  , int si , int ei) {
          
          

           if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;

        // Divide and sort both halves
        mergesort(nums, si, mid);
        mergesort(nums, mid + 1, ei);

          int i = si;
          int j = mid+1;
          int k = 0;
          int arr[] = new int[ei - si + 1];

          while(i <= mid && j <= ei) {
              if(nums[i] < nums[j]) {
                 arr[k] = nums[i];
                 i++;
              } else {
                 arr[k] = nums[j];
                 j++;
              }
              k++;
          }
          while(i <= mid) {
             arr[k] = nums[i];
             i++;
             k++;

          }
          while(j <= ei) {
             arr[k] = nums[j];
             j++;
             k++;
          }
        for(int c = 0; c < arr.length; c++) {
             nums[c+si] = arr[c];
        }
          
     }
}