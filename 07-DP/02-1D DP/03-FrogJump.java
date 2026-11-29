//We are using hashmap here because for jumping to the next index we must check wheter that index is there or not.
//From one index we can jump the same jump ot jump-1 or jump+1, if jump is 2 we can go and jump 1,2,3 accordingly to the next stone.
//Then on every index we have 3 options and we will add 3 conditions accordingly.
//Because of hashmap the implementation is little bit different so have a look at the syntax.
class Solution {
    public boolean canCross(int[] stones) {
        if (stones[1] != 1)
            return false;
        Boolean[][] dp = new Boolean[stones.length][stones.length];
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < stones.length; i++) {
            //stones,index
            hm.put(stones[i], i);
        }
        return check(stones, 1, 1, hm, dp);
    }

    private boolean check(int[] stones, int i, int jump, HashMap<Integer, Integer> hm, Boolean[][] dp) {
        if (i == stones.length - 1) {
            return true;
        }
        boolean first = false;
        boolean second = false;
        boolean third = false;
        if (dp[i][jump] != null)
            return dp[i][jump];
        if (jump - 1 > 0 && hm.containsKey(stones[i] + (jump - 1))) {
            first = check(stones, hm.get(stones[i] + (jump - 1)), jump - 1, hm, dp);
        }
        if (hm.containsKey(stones[i] + jump)) {
            second = check(stones, hm.get(stones[i] + jump), jump, hm, dp);
        }
        if (hm.containsKey(stones[i] + (jump + 1))) {
            third = check(stones, hm.get(stones[i] + (jump + 1)), jump + 1, hm, dp);
        }
        return dp[i][jump] = first || second || third;
    }
}
