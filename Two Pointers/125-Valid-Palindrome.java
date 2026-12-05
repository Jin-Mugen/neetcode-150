// https://leetcode.com/problems/valid-palindrome/description/

// Using 2 pointer with help of alphanumeric checks

class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int si=0, ei = n-1;

        while(si<=ei && si<n && ei>=0){
            while(si<n && !Character.isLetterOrDigit(s.charAt(si))){
                si++;
            } 

            while(ei>=0 && !Character.isLetterOrDigit(s.charAt(ei))){
                ei--;
            } 

            if(si<=ei && si<n && ei>=0){
                if(Character.toLowerCase(s.charAt(si)) == Character.toLowerCase(s.charAt(ei))) {
                    si++;
                    ei--;
                }
                else{
                    return false;
                }
            }
        }

        return true;
    }
}

// Using reverse of string with stringbuilder
class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder newStr = new StringBuilder();

        for(char ch: s.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                newStr.append(Character.toLowerCase(ch));
            }
        }

        return newStr.toString().equals(newStr.reverse().toString());
    }
}
