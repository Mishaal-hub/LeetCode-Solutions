class Solution {
    public boolean isValid(String s) {
        char st[]=new char[s.length()];
        int top=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('||c=='{'||c=='['){
               // ++top;
                st[++top]=c;
                
            }
            else{
               if(top==-1){
                return false;
               }
               char ch=st[top--];
               if(c==')'&&ch!='('||c==']'&&ch!='['||c=='}'&&ch!='{'){
                return false;
               }
            }
        }
        return top==-1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna