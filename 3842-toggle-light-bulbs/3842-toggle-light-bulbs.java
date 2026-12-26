class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] light = new boolean[101];

        for(int bulb: bulbs){
            light[bulb]=!light[bulb];
        }

        List<Integer> ans=new ArrayList<>();

        for(int bulb=1;bulb<=100;bulb++){
            if(light[bulb]){
                ans.add(bulb);
            }
        }

        return ans;
        
    }
}