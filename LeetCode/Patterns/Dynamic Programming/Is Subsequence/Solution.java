class Solution {
    public boolean isSubsequence(String s, String t) {
        int i, j = 0;
        for( i=0; i<s.length() && j<t.length();i++) {
            while(j<t.length() && s.charAt(i)!=t.charAt(j)) { j++; }
            j++;               
        }
        return i==s.length();        
    }
}