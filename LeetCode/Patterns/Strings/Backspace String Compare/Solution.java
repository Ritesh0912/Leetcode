class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder result = new StringBuilder();
        StringBuilder stringbuild = new StringBuilder();
        for(int i=0; i<s.length();i++){
            char current = s.charAt(i);
            if(current!='#'){
                result.append(current);
            }
            else if(result.length()>0){
                result.deleteCharAt(result.length()-1);
            }
        }

        for(int j=0; j<t.length();j++){
            char curr = t.charAt(j);
            if(curr!='#'){
                stringbuild.append(curr);
            }
            else if(stringbuild.length()>0){
                stringbuild.deleteCharAt(stringbuild.length()-1);
            }
        }
        // String Scurr = result.toString();
        // String Tcurr = stringbuild.toString();

        return result.toString().equals(stringbuild.toString());

        
        
    }
}