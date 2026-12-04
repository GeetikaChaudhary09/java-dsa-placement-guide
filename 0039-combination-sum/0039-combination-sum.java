class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, candidates, target, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int idx, int[] arr, int target, List<Integer> temp, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (idx == arr.length || target < 0) return;

        temp.add(arr[idx]);
        solve(idx, arr, target - arr[idx], temp, ans);

        temp.remove(temp.size() - 1);
        solve(idx + 1, arr, target, temp, ans);
    }
}