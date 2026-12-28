class Solution {
    public int repeatedNTimes(int[] nums) {
         int n = nums.length;
        HashMap<Integer , Integer>map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            map.put(nums[i] , map.getOrDefault(nums[i] , 0) +1);
        }
        int max = 0;
        int ans = 0;
        for(int key : map.keySet()) {
            if(map.get(key) > max) {
                max = map.get(key);
                ans = key;
            }
        }
      return ans;
    }
}