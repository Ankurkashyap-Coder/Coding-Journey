class Program163Leet {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        else{
            for(int i=0;i<t.length() - 1;i++){
                for(int j=i+1;j<t.length();j++){
                 boolean temp = (s.charAt(i) == s.charAt(j));
                 boolean count = (t.charAt(i) == t.charAt(j));
                  if(temp != count){
                    return false;
                }
                 
                 }
                
            }
            return true;
        }
    }
}