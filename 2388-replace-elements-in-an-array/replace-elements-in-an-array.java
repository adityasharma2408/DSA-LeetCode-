class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for (int i=0;i<operations.length;i++){
            int o=operations[i][0];
            int n=operations[i][1];
            int in=map.get(o);

            nums[in]=n;
            map.remove(o);
            map.put(n,in);
        }
        return nums;
    }
}