class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        int[][] arr = new int[n][2];

        for(int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> index = new PriorityQueue<>();
        PriorityQueue<Integer> value = new PriorityQueue<>();
        index.add(arr[0][1]);
        value.add(arr[0][0]);

        for(int i = 1; i < n; i++) {
            if(arr[i][0] - arr[i-1][0] <= limit) {
                index.add(arr[i][1]);
                value.add(arr[i][0]);
                continue;
            }
            while(!index.isEmpty()) {
                int idx = index.poll();
                int val = value.poll();
                nums[idx] = val;
            }
            index.add(arr[i][1]);
            value.add(arr[i][0]);
        }

        while(!index.isEmpty()) {
            int idx = index.poll();
            int val = value.poll();
            nums[idx] = val;
        }

        return nums;
    }
}