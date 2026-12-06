public class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        Arrays.sort(citations);
        
        int hIndex = 0;
        for(int i =0; i<n ; i++){
            int ele = citations[i];
            int cnt = n-i;
            if(ele>=cnt){
                hIndex = Math.max(cnt, hIndex);
            }
        }
        return hIndex;
    }
}