class Solution {
    public int majorityElement(int[] nums) {
       int max=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int x=map.get(nums[i]);
                map.replace(nums[i],x+1);
            }else{
                map.put(nums[i],1);
            }
        }
        for(int x:map.values()){
            if(x>max){
                max=x;
            }
        }
        for(int x:map.keySet()){
            if(map.get(x)==max){
                return x;
            }
        }
        // return map.getKey(max);
        return max; 
    }
}