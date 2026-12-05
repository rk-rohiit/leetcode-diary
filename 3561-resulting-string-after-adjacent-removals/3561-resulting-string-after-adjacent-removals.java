class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i= 0; i<n;i++){
            char ch = s.charAt(i);
            int len = sb.length();
            if(len > 0){
                int dif = Math.abs(sb.charAt(len - 1) - ch);
                if(dif == 1 || dif == 25){
                    sb.deleteCharAt(len - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna