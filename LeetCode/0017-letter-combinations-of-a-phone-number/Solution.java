class Solution {
    public static final String[] key={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> res=new ArrayList<>();
        if(digits.isEmpty()){
            return res;
        }
        back(digits,0,new char[digits.length()],res);
        return res;
    }
    public void back(String digit,int i,char[] path,List<String> res){
        if(i==digit.length()){
            res.add(new String(path));
            return;
        }
        String letter=key[digit.charAt(i)-'0'];
        for(char c:letter.toCharArray()){
            path[i]=c;
            back(digit,i+1,path,res);
        }
    }
}