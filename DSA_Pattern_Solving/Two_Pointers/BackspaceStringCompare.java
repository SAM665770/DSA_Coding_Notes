public class BackspaceStringCompare {
    // Time Complexity: O(n + m)
    // Space Complexity: O(n + m)
    public boolean backspaceCompare(String s, String t) {
        return buildString(s).equals(buildString(t));
    }

    public String buildString(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != '#') {
                sb.append(ch);
            } else {
                if (sb.length() > 0) {
                    sb = sb.deleteCharAt(sb.length() - 1);
                }
            }
        }
        return sb.toString();
    }

    // Two Pointer Approach (Optimal)
    // Time Complexity: O(n + m) - traverse both strings once from end
    // Space Complexity: O(1) - only using constant extra space
    public boolean backspaceCompare2(String s, String t) {
        int i=s.length()-1;
        int j=t.length()-1;
        int skip_s=0;
        int skip_t=0;

        while(i>=0 || j>=0){
            while(i>=0){
                char ch = s.charAt(i);
                if(ch=='#'){
                    skip_s++;
                    i--;
                }else if(skip_s>0){
                    skip_s--;
                    i--;
                }else{
                    break;
                }
            }

            while(j>=0){
                char ch = t.charAt(j);
                if(ch=='#'){
                    skip_t++;
                    j--;
                }else if(skip_t>0){
                    skip_t--;
                    j--;
                }else{
                    break;
                }
            }

            char first = i>=0 ? s.charAt(i):' ';
            char second = j>=0 ? t.charAt(j):' ';
            if(first!=second){
                
                return false;
            }
            i--;
            j--;
        }
        return true;
    }

    public static void main(String args[]){
        BackspaceStringCompare solution = new BackspaceStringCompare();
        String s = "a#c";
        String t = "b";
        System.out.println(solution.backspaceCompare(s, t));
        System.out.println(solution.backspaceCompare2(s, t));
    }
}
