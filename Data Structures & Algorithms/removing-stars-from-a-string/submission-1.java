public class Solution {
        public String removeStars(String s) {
                while (true) {
                            boolean flag = false;
                                        StringBuilder sb = new StringBuilder(s);
                                                    for (int i = 1; i < sb.length(); i++) {
                                                                    if (sb.charAt(i) == '*' && sb.charAt(i - 1) != '*') {
                                                                                        sb.delete(i - 1, i + 1);
                                                                                                            flag = true;
                                                                                                                                break;
                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                                        s = sb.toString();
                                                                                                                                                                                    if (!flag) {
                                                                                                                                                                                                    break;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                return s;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    
}