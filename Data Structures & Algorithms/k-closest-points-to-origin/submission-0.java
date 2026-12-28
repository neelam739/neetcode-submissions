class Solution {
    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> queue =
            new PriorityQueue<>((a, b) ->a[0]-b[0]);

        for (int[] i : points) {
            int dist = i[0] * i[0] + i[1] * i[1];
            queue.offer(new int[]{dist, i[0], i[1]});
        }

        int[][] res = new int[k][2];

        for (int j = 0; j < k; j++) {
            int[] p = queue.poll();
            res[j] = new int[]{p[1], p[2]};
        }

        return res;
    }
}