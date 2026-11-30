class Solution {
    public boolean isPalindrome(String s) {
        String s1="";
        // String s2="";
        for(char ch:s.toCharArray()){
           if(Character.isLetterOrDigit(ch)){
            s1+=ch;
           }
        }
        s1=s1.toLowerCase();
        int start=0,end=s1.length()-1;
        while(start<=end){
            if(s1.charAt(start)!=s1.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
