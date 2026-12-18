class Solution {
     int index = 0; 
    public String decodeString(String s) {
         String result = "";
        int number = 0;
        
        while (index < s.length()) {
            char ch = s.charAt(index);
            
        
            if (Character.isDigit(ch)) {
                number = number * 10 + (ch - '0');
            }
            
            
            else if (ch == '[') {
                index++;  
                String decoded = decodeString(s);
                
                for (int i = 0; i < number; i++) {
                    result += decoded;
                }
                number = 0;  
            }
            
            
            else if (ch == ']') {
                return result;
            }
            
           
            else {
                result += ch;
            }
            
            index++;
        }
        
        return result;
    }
}