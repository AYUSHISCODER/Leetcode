class Solution {
    public int countKDifference(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int ans=0;
        int count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
          count=count+map.getOrDefault(nums[i]+k,0)+map.getOrDefault(nums[i]-k,0);
          map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        return count;
    }
}