class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> m=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char sc=s.charAt(i);
            char tc=t.charAt(i);
            if(m.containsKey(sc)){
                if(m.get(sc)!=tc){
                    return false;
                }
            }
            else if(m.containsValue(tc)){
                return false;
            }
            m.put(sc,tc);
        }
        return true;

    }
}