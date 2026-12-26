class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101];
        List<Integer> ans = new ArrayList<>();

        for(int bulb: bulbs) {
            state[bulb]++;
        }
        
        for(int i = 1; i <= 100; i++) {
            if((state[i] & 1) == 0) {
                continue;
            }
            ans.add(i);
        }

        return ans;
    }
}