class Solution {
    public boolean palindrome(String s){
        
        int l = 0;
        int r = s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
    public List<List<String>> backtrack(String s , List<List<String>> res, List<String> curr){
        if(s.isEmpty()){
            res.add(new ArrayList<>(curr));
            return res;
        }
        for(int i = 1;i<=s.length();i++){
            if(palindrome(s.substring(0,i))){
                curr.add(s.substring(0,i));
                backtrack(s.substring(i),res,curr);
                curr.remove(curr.size()-1);
            }
        }
        return res;
    }
    public List<List<String>> partition(String s) {
        return backtrack(s ,new ArrayList<>(),new ArrayList<>());
    }
}