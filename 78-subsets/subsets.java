class Solution {
   static void sub(int i,int [] arr,List<Integer> res,List<List<Integer>> ans){
        if(i==arr.length){
            ans.add(new ArrayList <>(res));
            return;
        }
        res.add(arr[i]);
        sub(i+1,arr,res,ans);
        res.remove(res.size()-1);
        sub(i+1,arr,res,ans);

   }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> res=new ArrayList<>();
        List<List<Integer> >ans=new ArrayList<>();
        sub(0,nums,res,ans);
        return ans;
    }
}