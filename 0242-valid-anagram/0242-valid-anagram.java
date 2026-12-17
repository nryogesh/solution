class Solution {
    public boolean isAnagram(String s, String t) {

       HashMap<Character,Integer> a=new HashMap<>();
       for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(a.containsKey(c)){
            a.put(c,a.get(c)+1);
        }
        else{
            a.put(c,1);
        }
       }
       for(char b:t.toCharArray()){
        if(a.containsKey(b)){
             a.put(b,a.get(b)-1);
            if(a.get(b)==0){
                a.remove(b);

            }
           
        }
        else{
            return false;
        }

       }
return a.isEmpty();
    }
}