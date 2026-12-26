class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i < bulbs.size(); i++){
            int bulb = bulbs.get(i);
            freq.put(bulb, freq.getOrDefault(bulb, 0) + 1);
        }
        for(int bulb : freq.keySet()){
            if(freq.get(bulb) % 2 != 0){
                ans.add(bulb);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}