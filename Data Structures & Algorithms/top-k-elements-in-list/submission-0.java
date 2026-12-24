class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Create a HashMap to store each number and its frequency.
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count how many times each number appears in the array.
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create a Min Heap (PriorityQueue).
        // Compare numbers based on their frequencies in the HashMap.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(map.get(a), map.get(b))
        );
        // Step 3: Add all unique numbers into the Min Heap.
        for (int num : map.keySet()) {
            minHeap.offer(num);

            // If heap size exceeds k, remove the least frequent number.
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Step 4: Create an array to store the k most frequent numbers.
        int[] result = new int[k];

        // Remove elements from the heap and store them in the result.
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }

        return result;
    }
}