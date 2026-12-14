class Solution {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        List<Integer> can = new ArrayList<>();
        for (int num : candidates) {
            can.add(num);
        }
        Collections.sort(can);  // Sort first!
        backtracking(can, target, result, subset, 0);
        return result;
    }
    
    private static void backtracking(List<Integer> can, int target, List<List<Integer>> result, List<Integer> subset, int start){
        if(target <= 0){
            if(target == 0){
                result.add(new ArrayList<>(subset));
            }
            return;
        }
        for(int i = start; i < can.size(); i++){
            // Skip duplicates
            if(i > start && can.get(i).equals(can.get(i-1))) {
                continue;
            }
            int holder = can.get(i);
            subset.add(holder);
            backtracking(can, target - holder, result, subset, i + 1);
            subset.remove(subset.size() - 1);
        }
    }

}
