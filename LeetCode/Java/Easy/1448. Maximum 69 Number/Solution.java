class Solution {
    public int maximum69Number(int num) {
        int flag = 0;
        StringBuilder res = new StringBuilder();
        String s1 = String.valueOf(num);
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == '6' && flag == 0) {
                res.append('9');
                flag = 1;
                continue;
            }
            res.append(s1.charAt(i));

        }
        return Integer.parseInt(res.toString());
    }
}