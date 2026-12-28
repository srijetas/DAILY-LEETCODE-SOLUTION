class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];

        for(int i=0;i<n;i++){
            int v=lights[i];

            if(v>0){
                int left=Math.max(0,i-v);
                int right=Math.min(n-1,i+v);

                diff[left]++;
                diff[right+1]--;
            }
        }

        int sum=0;
        int count=0;
        int ans=0;

        for(int i=0;i<n;i++){
            sum+=diff[i];

            if(sum==0){
                count++;
            }
            else{
                ans+=(count+2)/3;
                count=0;
            }
        }

         ans+=(count+2)/3;
         return ans;
    }
}