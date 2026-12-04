class Solution {
    public boolean checkString(String s) {
        int b_ind =-1;
       
        if(s.length()==1){
            return true;
            
        }
        for(int i = 0; i < s.length()-1;i++){
            if(s.charAt(i)=='b'){
                b_ind = i;
                break;
            }
        }
        if(b_ind==-1)return true;
        for(int j =  b_ind; j<s.length();j++){
            if(s.charAt(j)=='a')return false;
        }
        return true;
    }
}