public class Solution {
    public int HIndex(int[] citations) {
        int n = citations.Length;
        Array.Sort(citations);
        
        int hVal = 0;
        for(int i =0; i<n ; i++){
            int ele = citations[i];
            int cnt = n-i;
            if(ele <= cnt){
                hVal = Math.Max(ele, hVal);
            }
        }
        return hVal;
    }
}