class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] arr1=new int[nums.length/2];
        int[] arr2=new int[nums.length/2];
        int x=0,y=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0 && x<arr1.length){
                arr1[x]=nums[i];
                x++;
            }else if(nums[i]<0 && y<arr1.length){
                arr2[y]=nums[i];
                y++;
            }
        }
        x=0;
        y=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0 && x<arr1.length){
                nums[i]=arr1[x];
                x++;
            }else{
                nums[i]=arr2[y];
                y++;
            }
        }
        return nums;
        
    }
}