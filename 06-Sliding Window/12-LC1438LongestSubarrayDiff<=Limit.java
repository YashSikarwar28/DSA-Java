//Same as continuous subarray question
class Solution {
    public long continuousSubarrays(int[] nums) {
        Deque<Integer> min = new ArrayDeque<>();
        Deque<Integer> max = new ArrayDeque<>();
        int j = 0;
        long c = 0;
        for (int i = 0; i < nums.length; i++) {
            while (!min.isEmpty() && nums[min.peekLast()] > nums[i]) {
                min.pollLast();
            }
            min.offerLast(i);
            while (!max.isEmpty() && nums[max.peekLast()] < nums[i]) {
                max.pollLast();
            }
            max.offerLast(i);
            while (nums[max.peekFirst()] - nums[min.peekFirst()] > 2) {
                if (max.peekFirst() == j) {
                    max.pollFirst();
                }
                if (min.peekFirst() == j) {
                    min.pollFirst();
                }
                j++;
            }
            c += i - j + 1;
        }
        return c;
    }
}
