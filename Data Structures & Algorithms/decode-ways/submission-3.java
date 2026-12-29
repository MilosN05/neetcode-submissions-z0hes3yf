class Solution {
    
    int[] brojPutanja;
    public int numDecodings(String s) {
        brojPutanja = new int[s.length()];
        return dfs(0, s);
    }

    public int dfs(int i, String s) {

        if (i==s.length()) {
            return 1;
        }

        if (s.charAt(i)=='0')
            return 0;

        if (brojPutanja[i]!=0)
            return brojPutanja[i];

        int res = dfs(i+1,s);

        if (i+1<s.length() && (s.charAt(i)=='1' || (s.charAt(i)=='2' && (Character.getNumericValue(s.charAt(i+1))<=6 ))))  
        res += dfs(i+2,s);


        brojPutanja[i]=res;
        return res;
        
    }
}
