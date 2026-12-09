class Solution {
    public boolean isPalindrome(String s) {
       String s1= s.toLowerCase();
        char [] a= s1.toCharArray();
        int i=0; 
       int j=a.length-1;
       while(i<=j){
        char temp=a[i];
        if(Character.isLetterOrDigit(a[i]) && Character.isLetterOrDigit(a[j] )){
            if(a[i]==a[j]){
                i++;
                j--;
            }else{
                return false;
            }
            
        }else if(Character.isLetterOrDigit(a[j])== false){
            j--;
            continue;
        }else{
            i++;
            continue;
        }
       }return true;
    }
}