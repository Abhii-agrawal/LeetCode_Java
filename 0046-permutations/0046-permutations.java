class Solution {
    public List<List<Integer>> permute(int[] nums) {
        
        boolean [] freq = new boolean[nums.length];
        List<Integer> ds = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        perm(nums,ds,ans,freq);

        return ans;


    }

    public void perm(int [] arr , List<Integer> ds , List<List<Integer>> ans , boolean[] freq){
          
          int n = arr.length;
        if(ds.size()==n){
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int i=0;i<n;i++){

            if(freq[i]==false){
                 freq[i]=true;
                ds.add(arr[i]);
                perm(arr,ds,ans,freq);
                ds.remove(ds.size()-1);
                freq[i]=false;

            }
        }
    }
}