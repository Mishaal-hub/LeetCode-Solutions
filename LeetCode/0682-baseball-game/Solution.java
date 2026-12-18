class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer> st=new Stack<>();
       for(int i=0;i<operations.length;i++){
        if(operations[i].equals("C")){
          st.pop();
        }
        else if(operations[i].equals("D")){
          st.push(st.peek()*2);
        }
        else if(operations[i].equals("+")){
          int a=st.pop();
          int b=st.peek();
          st.push(a);
          st.push(a+b);
        }
        else{
          st.push(Integer.parseInt(operations[i]));
        }
       }
       int s=0;
       while(st.size()>0){
        s+=st.pop();
       }
       return s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna