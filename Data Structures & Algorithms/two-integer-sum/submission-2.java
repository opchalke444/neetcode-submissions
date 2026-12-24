class Solution {
    public int[] twoSum(int[] nums, int target) {

        // Create a HashMap to store:
        // Key   = Array element
        // Value = Index of that element
        HashMap<Integer, Integer> map = new HashMap<>();

        // Traverse the array one element at a time
        for (int i = 0; i < nums.length; i++) {

            // Find the number needed to reach the target
            // Example: target = 9, nums[i] = 2
            // complement = 9 - 2 = 7
            int complement = target - nums[i];

            // Check if the complement already exists in HashMap
            if (map.containsKey(complement)) {

                // If found, return the index of the complement
                // and the current element's index
                return new int[] {map.get(complement), i};
            }

            // If complement is not found,
            // store the current element and its index
            // This allows future elements to find it
            map.put(nums[i], i);
        }

        // Return an empty array if no valid pair is found
        return new int[] {};
    }
}