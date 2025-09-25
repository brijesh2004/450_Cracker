public class Array_Subset {
    public boolean isSubset(int a[], int b[]) {
        // Your code here
        Map<Integer , Integer> mp = new HashMap();
        
        for(int i=0;i<a.length;i++){
            if(mp.get(a[i])!=null){
                mp.put(a[i] , mp.get(a[i])+1);
            }else{
                mp.put(a[i] , 1);
            }
        }
        
        for(int i=0;i<b.length;i++){
            if(mp.get(b[i])==null||mp.get(b[i])==0) return false;
            mp.put(b[i] , mp.get(b[i])-1);
        }
        return true;
    }
}
