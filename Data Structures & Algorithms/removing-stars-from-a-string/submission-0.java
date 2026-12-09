class Solution {
    public String removeStars(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<n;i++){
            if(s.charAt(i)!='*'){
                st.push(s.charAt(i));
            }
            if(s.charAt(i)=='*'){
                st.pop();
            }
        }
        StringBuilder sb= new StringBuilder();
        for(char ch:st){
            sb.append(ch);
        }
        return sb.toString();
    }
}
