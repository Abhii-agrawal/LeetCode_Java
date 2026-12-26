class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int tg) {


        List<List<Integer>>  ans = new ArrayList<>();
        
        findComb(0,arr,tg,ans,new ArrayList<>());

        return ans;
        
    }

    public static  void findComb( int idx ,int [] arr , int tg , List<List<Integer>> ans , List<Integer> ds ){

       int n = arr.length;

       if(idx>=n){
        if(tg==0) {
            ans.add(new ArrayList<>(ds));
        }
        return ;
       }
            // pick condition

       if(arr[idx]<=tg){
        ds.add(arr[idx]);
        findComb(idx,arr , tg-arr[idx],ans,ds);
        ds.remove(ds.size()-1);
       }

       // not pick 
       findComb(idx+1,arr,tg,ans,ds);
       
    }
}