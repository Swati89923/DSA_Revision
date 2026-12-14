class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');
        
        Deque<Character> st = new ArrayDeque<>();
        
        for(char ch : s.toCharArray()) {
            if(ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            } else {
                if(st.isEmpty()) {
                    return false;
                }
                if(st.pop() != map.get(ch)){
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}