class Solution {
    public boolean isAlphanumeric(char ch){
        if(ch>='A' && ch<='Z' || ch>='a' && ch<='z' || ch>='0' && ch<='9' ){
            return true;
        }
        else
            return false;
      }


    public boolean isPalindrome(String s) {
      int i=0;
      int j = s.length() -1;

      while(i<j){
        char start = s.charAt(i);
        char end = s.charAt(j);
        
         if(!isAlphanumeric(start)){
                i++;
                continue;
            }

         if(!isAlphanumeric(end)){
                j--;
                continue;
            }

        if(Character.toLowerCase(start)!=Character.toLowerCase(end)){  

            return false;
        }

        i++;
        j--;
        
      }

      return true;

    
    }
}