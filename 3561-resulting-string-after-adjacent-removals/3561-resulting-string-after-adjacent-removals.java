class Solution {
    public String resultingString(String s) {
        char [] st = new char[s.length()];
        int top = -1;
        for(char c: s.toCharArray()){
            if(top == -1){
                st[++top] = c;
            }
            else{
                int diff = Math.abs(st[top] - c);
                if(diff == 1 || diff == 25){
                    top--;
                }
                else{
                    st[++top] = c;
                }
            }
        }
        return new String(st, 0, top+1);
    }
}