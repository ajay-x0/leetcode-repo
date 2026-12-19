class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int pos=0;

        for(String word : words){
            for(int i=0; i<word.length(); i++){
                
                if(pos == s.length() || s.charAt(pos) != word.charAt(i)){
                    return false;
                }
                pos++;
            }
            if(pos == s.length()){
                return true;
            }
        }
        return false;
    }
}