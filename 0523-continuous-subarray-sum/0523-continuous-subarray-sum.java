
class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Long, Integer> map = new HashMap<>();

        // Initially prefix sum = 0, at index -1
        map.put(0L, -1);

        long prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            // Handle k = 0 separately
            long remainder = (k == 0)
                    ? prefixSum
                    : prefixSum % k;

            if (map.containsKey(remainder)) {

                int prevIndex = map.get(remainder);

                // Subarray length must be at least 2
                if (i - prevIndex >= 2) {
                    return true;
                }

            } else {
                // Store only the first occurrence
                map.put(remainder, i);
            }
        }

        return false;
    }
}
