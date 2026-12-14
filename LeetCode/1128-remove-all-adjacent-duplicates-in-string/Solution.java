class Solution {
    public String removeDuplicates(String s) {
        char stack[]=new char[s.length()];
        int top=-1;
        for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         if(top!=-1&&stack[top]==ch){
            top--;
         }  
         else{
            top++;
            stack[top]=ch;
         }
        }
         String ans = "";
        for (int i = 0; i <= top; i++) {
            ans += stack[i];
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna