class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        List<Integer>[] index = new ArrayList[26];

        for(int i = n - 1; i >= 0; i--) {
            int x = s.charAt(i)-'a';
            if(index[x] == null) {
                index[x] = new ArrayList<>();
            }
            index[x].add(i);
        }

        long ans = 0;

        for(int i = 0; i < n; i++) {
            int x = t.charAt(i)-'a';
            int j = index[x].remove(index[x].size()-1);
            ans += Math.abs(i - j);
        }

        return ans;
    }
}