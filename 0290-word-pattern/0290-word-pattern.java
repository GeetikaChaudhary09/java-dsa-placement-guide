class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] w = s.split(" ");
        if(pattern.length()!=w.length) return false;
        for(int i=0;i<w.length;i++){
            for(int j=0;j<i;j++){
                if((pattern.charAt(i)==pattern.charAt(j))!=w[i].equals(w[j])){
                    return false;
                }
            }
        }
        return true;
    }
}