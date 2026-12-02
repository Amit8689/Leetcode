class Solution {
    public boolean isAlphaNumeric(char ch){
        return (ch >= 'a' && ch<= 'z') ||
               (ch >= 'A' && ch<= 'Z') ||
               (ch >= '0' && ch<='9');
    }
    public boolean isPalindrome(String s) {
        StringBuilder sb= new StringBuilder();
        StringBuilder sbi=new StringBuilder();
        for(int i=0;i<s.length();i++){
             if(isAlphaNumeric(s.charAt(i))==true){
                sb.append(Character.toLowerCase(s.charAt(i)));
             }
        }
        for(int i=s.length()-1;i>=0;i--){
            if(isAlphaNumeric(s.charAt(i))==true){
                sbi.append(Character.toLowerCase(s.charAt(i)));
             }
        }
        if(sb.toString().equals(sbi.toString())){
            return true;
        }
        return false;
    }
}