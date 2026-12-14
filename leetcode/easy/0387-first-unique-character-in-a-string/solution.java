class Solution {
    public int firstUniqChar(String s) {
      int index=-1;
      int i=0;
      int n=s.length();
      while(i<n){
        int j=0;
        while(j<n){
            if(s.charAt(i)==s.charAt(j)){
                index++;
            }
            j++;
            if(index>0){
                break;
            }
        }
        if(index==0){
            index=i;
            return index;
        }else{
            i++;
            index=-1;
        }
      }if (index== -1){
        return index;
      }
      return index;
    }
}