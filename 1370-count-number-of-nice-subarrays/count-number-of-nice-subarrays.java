class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int odd=0;
        int result=0;
        map.put(0,1);
        for(int num: nums){
            if(num% 2!=0){
                odd++;
                 

            }
            result+=map.getOrDefault((odd-k),0);
            map.put(odd,map.getOrDefault(odd,0)+1);
        }
        return result;
    }
}