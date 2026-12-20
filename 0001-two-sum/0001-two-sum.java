class Solution {
    public int[] twoSum(int[] nums, int t) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int b = t - nums[i];

            if(map.containsKey(b))
                return new int[]{i, map.get(b)};

            map.put(nums[i], i);
        }

        return new int[]{};

    }
}