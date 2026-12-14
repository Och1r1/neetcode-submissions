public class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        dfs(0, 0, "", res, n);

        return res;
    }

    public void dfs(int opening, int closing, String s, List<String> res, int n){
        if(opening == closing && (opening + closing) == 2 * n){
            res.add(s);
            return;
        }

        if(opening < n){
            dfs(opening + 1, closing, s + "(", res, n);
        }

        if(closing < opening){
            dfs(opening, closing + 1, s + ")", res, n);
        }
    }
}