class Solution {
    public boolean checkString(String s) {
       int n = s.length();
       boolean prevA = true;
       for(int i=1;i<n;i++){
          char ch = s.charAt(i);
          if(ch=='a' && s.charAt(i-1)=='b'){
             prevA = false;
          }
       }
       return prevA;
    }
}