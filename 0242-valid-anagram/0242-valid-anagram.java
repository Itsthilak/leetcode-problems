class Solution {
    public boolean isAnagram(String s, String t) {
        int a = s.length();
        int b= t.length();
        char A[]=s.toCharArray();
        char B[]=t.toCharArray();
        Arrays.sort(A);
        Arrays.sort(B);
        String S=new String(A);
        String T=new String(B);
        if(S.equals(T)){
            return true;
        }
            return false;       
                   

        }
        
    }
