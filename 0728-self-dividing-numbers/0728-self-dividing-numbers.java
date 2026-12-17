class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(i<10)
            {
                 if(i%i==0){
                a.add(i);
            }}
            else{
                int b=i;
                boolean c=true;
               while(b!=0){
                int r=b%10;
                if(r==0||i%r!=0){
                    c=false;
                    break;
                                        
                }
                else{
                    b=b/10;
                }
               
            }
            if(c){
                a.add(i);
            }

            }
           
        }
           return a;
    }
}