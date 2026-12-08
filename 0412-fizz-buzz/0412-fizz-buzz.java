class Solution {
    public List<String> fizzBuzz(int n) {
        ArrayList<String> A = new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(i%3==0&&i%5==0){
                A.add("FizzBuzz");
            }else if(i%3==0){
                A.add("Fizz");
            }else if(i%5==0){
                A.add("Buzz");
            }else{
                A.add(String.valueOf(i));
            }  
             
        }
        return A;
    }
}