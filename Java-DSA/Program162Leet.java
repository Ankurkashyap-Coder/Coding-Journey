class Program162Leet {
    public String longestCommonPrefix(String[] strs) {
        StringBuffer res = new StringBuffer();
        String ref = strs[0];
        int n = strs.length;
        for(int i=0;i<ref.length();i++){
            char c = ref.charAt(i);
            for(int j=1;j<n;j++){
                if(i==strs[j].length() || strs[j].charAt(i)!=c){
                    return res.toString();
                }
            }
            res.append(c);
        }
        return res.toString();
    }
}