class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // bucket will contain 1 - [1] , 2 - [2] , 3 - [3]
        List<Integer>[] bucket = new List[nums.length + 1];
        // frequencyMap will contain 1 - 1, 2 - 2, 3 - 3
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i], 0) + 1);
        }

        for(int key: frequencyMap.keySet()){
            int frequency = frequencyMap.get(key);

            if(bucket[frequency] == null){
                bucket[frequency] = new ArrayList<>();
            }

            bucket[frequency].add(key);
        }

        int[] res = new int[k];
        int counter = 0;
        
        for(int i = bucket.length - 1; i >= 0 && counter < k; i--){
            if(bucket[i] != null){
                for(Integer num: bucket[i]){
                    res[counter++] = num;
                }
            }

        }


        return res;
    }
}
