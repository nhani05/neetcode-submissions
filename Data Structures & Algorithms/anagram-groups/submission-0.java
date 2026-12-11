class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for(int i = 0; i < strs.length; i++) {
            char[] tmp = strs[i].toCharArray();
            Arrays.sort(tmp);
            String k = new String(tmp);
            if(!mp.containsKey(k)) {
                mp.put(k, new ArrayList<String>());
            }
            mp.get(k).add(strs[i]);
        }
        return new ArrayList<>(mp.values());
    }
}
