class Solution {
    public List<List<Integer>> permute(int[] nums) {
       List<List<Integer>> res=new ArrayList<>();
       back(nums,0,res);
       return res;
    }
    public void back(int a[],int k,List<List<Integer>> res){
        if(k==a.length){
            List<Integer> p=new ArrayList<>(k);
            for(int n:a){
                p.add(n);
            }
            res.add(p);
            return;
        }
       for(int i=k;i<a.length;i++){
        swap(a,k,i);
        back(a,k+1,res);
        swap(a,k,i);
       }
    }
    public void swap(int a[],int i,int j){
        int t=a[i];
        a[i]=a[j];
        a[j]=t;
    }
}