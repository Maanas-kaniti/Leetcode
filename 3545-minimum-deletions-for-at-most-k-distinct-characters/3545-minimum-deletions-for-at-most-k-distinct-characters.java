class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        
        int res = 0;
        if(map.size()<=k){
            return res;
        }
        else{
            
           List<Integer> l = new ArrayList<>(map.values());
           Collections.sort(l);
           for(int i = 0;i<l.size();i++){
            System.out.println(l.size());
            System.out.println(l.size()-(i+1));
            if(l.size()-i > k){
               res+=l.get(i);
            }
           }
           
        }
        return res;
    }
}