class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((int[] a, int[] b) -> (b[0] * b[0] + b[1] * b[1]) - (a[0] * a[0] + a[1] * a[1]));

        for(int[] point: points){
            if(pq.size() < k){
                pq.add(point);
            }
            else{
                int[] max = pq.peek();
                if((max[0] * max[0] + max[1] * max[1]) - (point[0] * point[0] + point[1] * point[1]) > 0){
                    pq.poll();
                    pq.add(point);
                }
            }
        }

        int[][] result = new int[k][];
        for(int i = 0; i < k; i++){
            result[i] = pq.poll();
        }
        return result;
    }
}
