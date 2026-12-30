class Solution {
    public boolean isNumber(String s) {
        boolean seendg = false;
        boolean seenexpo = false;
        boolean seendot = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                seendg = true;
            } else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (c == '.') {
                if (seendot || seenexpo) {
                    return false;
                }
                seendot = true;
            } else if (c == 'e' || c == 'E') {
                if (seenexpo || !seendg) {
                    return false;
                }
                seenexpo = true;
                seendg = false; 
            } else {
                return false;
            }
        }
        return seendg;
    }
}
