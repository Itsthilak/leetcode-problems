class Solution {
    public boolean isPalindrome(String s) {
        String S=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        char a[]=S.toCharArray();

        int i = 0;
        int j=a.length-1;
        while(i<j){
            char temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
            }
            String A=new String(a);
            if(A.equals(S)){
                return true;
            }
            return false;
    }
}