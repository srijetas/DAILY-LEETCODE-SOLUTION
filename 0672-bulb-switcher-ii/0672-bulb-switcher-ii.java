class Solution {
    public int flipLights(int n, int presses) {
        n=Math.min(n,6);

        Set<Integer> set=new HashSet<>();
        set.add((1<<n)-1);

        for(int count=0;count<presses;count++){
            Set<Integer> next=new HashSet<>();

            for(int state:set){
                next.add(state^((1<<n))-1);
                int even=0;
                int odd=0;
                int three=0;

                for (int bulb=0;bulb<n;bulb++){
                    if (bulb%2==0) even|=(1<<bulb);
                    else odd|=(1<<bulb);

                    if (bulb%3==0) three|=(1<<bulb);
                }

                next.add(state^odd);
                next.add(state^even);
                next.add(state^three);
            }

            set=next;
            


        }

        return set.size();
    }
}