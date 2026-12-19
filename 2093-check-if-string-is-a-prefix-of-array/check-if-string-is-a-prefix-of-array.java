class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder() ;
        for(String i : words){
            ans.append(i) ;
            if(ans.toString().equals(s))return true ;
        }
        return ans.toString().equals(s) ;
    }
}