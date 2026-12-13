class Solution {
    public List<List<Integer>> subsets(int[] nums) {
     List<List<Integer>> result = new ArrayList<>();
     List<Integer> temp = new ArrayList<>();

     backTrack(nums,0,result,temp); 
     return result;  
    }
    private void backTrack(int[] nums,int l,List<List<Integer>> result, List<Integer> temp){

        result.add(new ArrayList<>(temp));

        for(int i=l;i<nums.length;i++){
            temp.add(nums[i]);
            backTrack(nums,i+1,result,temp);
            temp.remove(temp.size()-1);
        }

    }
}
