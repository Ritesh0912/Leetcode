class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // int i = m-1;
        // int j = n-1;
        // int k = m+n -1;

        // while(j>=0){
        //     if(i>=0 && nums1[i] > nums2[j]){
        //         nums1[k] = nums1[i];
        //         i--;
        //         k--;
        //     }
        //     else{
        //         nums1[k] = nums2[j];
        //     }
        // }

        int r1 = m-1;
        int r2 = n-1;
        int wr = m+n-1;

        while(r2>=0){
            if(r1>=0 && nums1[r1] > nums2[r2]){
                nums1[wr]=nums1[r1];
                r1--;
            }
            else{
                nums1[wr] = nums2[r2];
                r2--;
            }
            wr--;
        }

        

        
    }
}