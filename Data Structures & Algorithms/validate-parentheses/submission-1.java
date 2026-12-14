class Solution {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> map = new HashMap<>();
        char[] chars = s.toCharArray();

        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        for (char ch : chars) {
            if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.empty()) {
                    return false;
                }
                char c = stack.pop();
                if (ch == map.get(c)) {
                    continue;
                } else {
                    return false;
                }
            } else if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
        }

        return stack.empty();
    }
}
