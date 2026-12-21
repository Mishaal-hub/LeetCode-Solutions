class Solution {
    public String decodeString(String s) {
        Stack<Integer> numstk=new Stack<>();
        Stack<String> strstk=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>=48&&c<=57){
                int num=0;
                while(i<s.length()&&s.charAt(i)>=48&&s.charAt(i)<=57){
                    num=num*10+(int)(s.charAt(i)-'0');
                    i++;
                }
                i--;
                numstk.push(num);
            }
            else if(c!=']') strstk.push(c+"");
            else{
                String str="";
                while (!strstk.peek().equals("[")) {
                    str = strstk.pop() + str;
                }
                strstk.pop();
                int r=numstk.pop();
                StringBuilder sb=new StringBuilder();
                while(r-->0) sb.append(str);
                strstk.push(sb.toString());
            }
        }
        StringBuilder ab=new StringBuilder();
        while(!strstk.isEmpty()){
            ab.insert(0,strstk.pop());
        }
        return ab.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna