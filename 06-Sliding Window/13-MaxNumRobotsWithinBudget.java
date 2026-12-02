//We have 2 arrays from which we have to get the max from one array and then calculate the budget.
//Only tricky part is that when the budget increases we have to shrink the window and then in the loop itself we have to update the buget again.
class Solution {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        Deque<Integer> dq = new ArrayDeque<>();
        long sum = 0;
        long cal_budg = 0;
        int ans = 0;
        int j = 0;
        for (int i = 0; i < chargeTimes.length; i++) {
            while (!dq.isEmpty() && chargeTimes[dq.peekLast()] <= chargeTimes[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            sum += runningCosts[i];
            cal_budg = chargeTimes[dq.peekFirst()] + (long) (i - j + 1) * sum;
            while (!dq.isEmpty() && cal_budg > budget) {
                if (dq.peekFirst() == j) {
                    dq.pollFirst();
                }
                sum -= runningCosts[j];
                j++;
                //Calculate the budget again -> if the deque is empty assign 0 else calculate.
                if (!dq.isEmpty()) {
                    cal_budg = chargeTimes[dq.peekFirst()] + (long) (i - j + 1) * sum;
                } else {
                    cal_budg = 0;
                }
            }
            ans = Math.max(ans, i - j + 1);
        }
        return ans;
    }
}
