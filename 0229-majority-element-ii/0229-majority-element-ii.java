class Solution {
    public List<Integer> majorityElement(int[] nums) {
      HashMap<Integer,Integer> map = new HashMap<>();
      int n = nums.length;
      ArrayList<Integer> list = new ArrayList<>();
      for(int num:nums){
       if(map.containsKey(num)) map.put(num,map.get(num)+1);
       else map.put(num,1);
      }
      for(int num : nums){
        if(map.get(num) > n/3 && !list.contains(num) ) list.add(num);
      }
      return list;
    }
}