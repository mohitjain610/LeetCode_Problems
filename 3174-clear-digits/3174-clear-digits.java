class Solution {
    public String clearDigits(String s) {
        char [] stack=new char[s.length()];
        int top=-1;
        for(int i=0;i<s.length();i++){
            if(top>=0 && (s.charAt(i)>='0' && s.charAt(i)<='9')){
                top--;
            }else {
                stack[++top]=s.charAt(i);
            }
        }
        return new String(stack,0,top+1);
    }
}