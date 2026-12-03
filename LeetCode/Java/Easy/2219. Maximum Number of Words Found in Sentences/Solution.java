class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxLen = 1;
        for(String sent: sentences) {
            int cnt = 1;
            for(int i=0; i<sent.length(); i++) {
                if(sent.charAt(i)==' ') cnt++;
            }
            maxLen = Math.max(maxLen, cnt);
        }
        return maxLen;
    }
}