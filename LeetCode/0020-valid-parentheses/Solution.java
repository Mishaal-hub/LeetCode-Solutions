class Solution {
    public boolean isValid(String s) {
        char a[]=new char[s.length()];
        int t=-1;
        for(int i=0;i<a.length;i++){
           char c=s.charAt(i);
           if(c=='('||c=='['||c=='{'){
            a[++t] = c;
           }
        else{
            if(t==-1){
                return false;
            }
            char l=a[t--];
            if(c==')' && l!='(' || c==']' && l!='[' || c=='}' && l!='{' ){
                return false;
            }
        }
        }
        return t==-1;
    }
}