//Similar to previous question just take a new array because we wnat to track the index and a variable to keep the track of the last index changed.
//Then we will run a while loop using the variable in the array and add in arraylist.
class Solution {
  public ArrayList<Integer> getLIS(int arr[]) {
    int[] dp = new int[arr.length];
    int[] ind = new int[arr.length];
    Arrays.fill(dp, 1);
    Arrays.fill(ind, -1);
    int maxind = 0;
    int maxlen = 1;
    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < i; j++) {
        if (arr[i] > arr[j] && dp[j] + 1 > dp[i]) {
          dp[i] = dp[j] + 1;
          ind[i] = j;
        }
      }
      if (dp[i] > maxlen) {
        maxlen = dp[i];
        maxind = i;
      }
    }
    ArrayList<Integer> ans = new ArrayList<>();
    while (maxind != -1) {
      ans.add(arr[maxind]);
      maxind = ind[maxind];
    }
    Collections.reverse(ans);
    return ans;
  }
}
