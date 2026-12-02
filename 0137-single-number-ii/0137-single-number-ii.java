class Solution {
    public int singleNumber(int[] nums) {
    //     HashMap<Integer , Integer>map = new HashMap<>();
    //     for(int i = 0; i < nums.length; i++) {
    //         map.put(nums[i] , map.getOrDefault(nums[i] , 0)+1);
    //     }
    //    for(int key : map.keySet()) {
    //       if(map.get(key) == 1) {
    //          return key;
    //       }
    //    }
    //   return -1;

     Arrays.sort(nums);
        for(int i = 0; i < nums.length-1; i+=3) {
            if(nums[i] != nums[i+1]) return nums[i];
        }
        return nums[nums.length - 1];
    }
}