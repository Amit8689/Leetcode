class Solution {
    public String largestOddNumber(String num) {
        int i;
        for(i=num.length()-1;i>=0;i--){
            if(num.charAt(i)%2!=0){
                break;
            }
        }
        return num.substring(0,i+1);
    }
}