class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for(String a : words){
            ans+=a;
            if(s.equals(ans)){
                return true;
            }
            if(a.length() > s.length()){
                return false;
            }
        }
        return false;
        
    }
}