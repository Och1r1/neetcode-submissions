class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // String for [0, 1, 0, 0, 0, ...] 26 elements for key
        // ArrayList<String> for cat, act
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for(String s: strs){
            // 0 0 0 0 0 ... 26 zeroes
            int[] count = new int[26];
            for(char c: s.toCharArray()){
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }
        
        return new ArrayList<>(map.values());
    }
}
