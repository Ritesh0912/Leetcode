class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int mul =  1 , maxmul = Integer.MIN_VALUE  ;
        for(int i = 0  ; i < n ; i++){
            maxmul = Math.max(maxmul , nums[i]);
            mul = nums[i];
            for(int j = i + 1 ; j < n ; j++){
                mul *= nums[j];
                maxmul = Math.max(maxmul , mul);
            }
        }
        // return (maxmul == Integer.MIN_VALUE) ? nums[0] : maxmul;
        return maxmul;
    }
}