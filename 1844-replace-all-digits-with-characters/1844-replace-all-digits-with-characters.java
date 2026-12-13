class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char c = ' ';
         for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                int dig = ch - '0';
                char ch1 = (char) (c + dig);
                sb.append(ch1);
            } else {
                c = ch;
                sb.append(c);
            }
        }
        return sb.toString();
    }
}