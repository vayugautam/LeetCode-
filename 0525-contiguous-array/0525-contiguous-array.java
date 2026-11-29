class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int balance = 0;
        int res = 0;

        for (int j = 0; j < nums.length; j++) {

            if (nums[j] == 1)
                balance++;
            else
                balance--;
            if (map.containsKey(balance)) {
                res = Math.max(res, j - map.get(balance));
            } else {
                map.put(balance, j);
            }
        }

        return res;
    }
}