class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int tg) {
        
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> ds = new ArrayList<>();
       Arrays.sort(arr);
       combSum(0,arr,tg,ans,ds);

       return ans ;
    }

    public static void combSum( int idx ,int[] arr , int tg , List<List<Integer>> ans , List<Integer> ds ){

        if(tg<0) return ;

        if(tg==0){
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int i=idx;i<arr.length;i++){
            if(i>idx && arr[i]==arr[i-1]) continue;

            if(arr[i]>tg) break;

            ds.add(arr[i]);
            combSum(i+1,arr,tg-arr[i],ans,ds);
            ds.remove(ds.size()-1);
        }
    }
}