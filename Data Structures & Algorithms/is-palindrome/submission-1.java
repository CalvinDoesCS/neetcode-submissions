class Solution {


    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        //Outliers 
        if(s.length() == 1){
            return true;
        }
        while(j>=i){
            //Pass if j or i is not a character
            char iChar = s.charAt(i);
            char jChar = s.charAt(j);
            if(!Character.isLetterOrDigit(iChar)){
                i++;
                continue;
            }
            else if(!Character.isLetterOrDigit(jChar)){
                j--;
                continue;
            }

            //Check if iChar and jChar are equal
            if(Character.toLowerCase(iChar) != Character.toLowerCase(jChar)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
