class Solution {
    public boolean isAnagram(String s, String t) {
        for(int i=0; i<s.length();i++){
            int count1=0;
            int count2=0;

            for(int j=0;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    count1++;
                }
            }

            for(int k=0;k<t.length();k++){
                if(s.charAt(i)==t.charAt(k)){
                    count2++;
                }
            }
            if(count1 != count2) return false;
        }
        return true;
    }
}