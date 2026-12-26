class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> a=new HashSet<>();
        for(int b:bulbs){
            if(a.contains(b)){
                a.remove(b);
            }
            else {
                a.add(b);
            }
        }
        List<Integer> c=new ArrayList<>(a);
        Collections.sort(c);
        return c;
    }
}