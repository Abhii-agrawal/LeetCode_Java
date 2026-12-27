class Solution {
    public List<List<String>> partition(String s) {


        List<List<String>> res = new ArrayList<>();
        List<String> ds = new ArrayList<>();

        Palpart(0,s,ds,res);
        return res;
        
    }

     public static void Palpart ( int idx , String s , List<String> curr , List<List<String>> res){
          
          int n = s.length();
        if(idx==n){
            res.add(new ArrayList<>(curr));
            return ;
        }

        for(int i=idx;i<n;i++){

            if( isPal(s,idx,i)){

                curr.add(s.substring(idx,i+1));
                Palpart(i+1,s,curr,res);
                curr.remove(curr.size()-1);
            }
        }
     }
       public static boolean isPal(String s , int l , int r){

            while(l<=r){
                if(s.charAt(l) != s.charAt(r)){
                    return false ;
                }
                l++;
                r--;
            }
            return true;
        }
    }
