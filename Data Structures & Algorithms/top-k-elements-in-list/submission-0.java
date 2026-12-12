class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> fre = new HashMap<>();
        for(int x : nums) {
            if(!fre.containsKey(x)) {
                fre.put(x, 1);
            } else {
                fre.put(x, fre.get(x) + 1);
            }
        }
        List<Map.Entry<Integer, Integer>> a = new ArrayList<>(fre.entrySet());
        a.sort((x, y) -> y.getValue() - x.getValue());
        int[] ans = new int[k];
        for(int i = 0; i < k; i++) {
            ans[i] = a.get(i).getKey();
        }
        return ans;
    }
}
