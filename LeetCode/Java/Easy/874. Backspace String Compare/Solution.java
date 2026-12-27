class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder result = new StringBuilder();
        StringBuilder stringbuild = new StringBuilder();
        for(int i=0; i<s.length();i++){
            char current = s.charAt(i);
            if(current!='#'){
                result.append(current);
            }
        }

        for(int j=0; j<t.length();j++){
            char curr = s.charAt(j);
            if(curr!='#'){
                stringbuild.append(curr);
            }
        }
        String Scurr = result.toString();
        String Tcurr = stringbuild.toString();

        if(Scurr.equals(Tcurr)){
            return true;
        }
        else{
            return false;
        }
        
    }
}