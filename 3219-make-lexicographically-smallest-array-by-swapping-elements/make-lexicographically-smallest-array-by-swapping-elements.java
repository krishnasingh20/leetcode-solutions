class Solution {
    class DSU {
        int n;
        int[] parent;
        int[] size;

        DSU(int n) {
            this.n = n;
            parent = new int[n];
            size = new int[n];
            for(int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int node) {
            if(node == parent[node]) {
                return node;
            }
            return parent[node] = find(parent[node]);
        }

        void union(int u, int v) {
            int p1 = find(u);
            int p2 = find(v);

            if(p1 == p2) {
                return;
            }

            if(size[p1] > size[p2]) {
                size[p1] += size[p2];
                parent[p2] = p1;
            }
            else {
                size[p2] += size[p1];
                parent[p1] = p2; 
            }
        }
    }
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        int[][] arr = new int[n][2];

        for(int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        DSU dsu = new DSU(n);

        for(int i = 1; i < n; i++) {
            if(arr[i][0] - arr[i-1][0] <= limit) {
                dsu.union(arr[i][1], arr[i-1][1]);
            }
        }

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int p = dsu.find(arr[i][1]);
            map.putIfAbsent(p, new ArrayList<>());
            List<Integer> ll = map.get(p);
            ll.add(arr[i][0]);
            nums[arr[i][1]] = p;//storing parent for later use to avoid recomputation
        }

        sort(map);

        int[] ans = new int[n];

        for(int i = n - 1; i >= 0; i--) {
            int p = nums[i];
            List<Integer> ll = map.get(p);
            ans[i] = ll.remove(ll.size()-1);
        }

        return ans;
    }
    private void sort(HashMap<Integer, List<Integer>> map) {
        for(int key: map.keySet()) {
            List<Integer> ll = map.get(key);
            Collections.sort(ll);
        }
    }
}