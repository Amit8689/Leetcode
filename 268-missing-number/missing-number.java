class Solution {
    public int missingNumber(int[] nums) {
        int count=0;
        boolean a=false;
        while(count<=nums.length){
            for(int i=0;i<nums.length;i++){
                if(count==nums[i]){
                    a=true;
                    i=nums.length;
                }
            }
            if(a==false){
                break; 
            }
            count++;
            a=false;
        }
        return count;
    }
}