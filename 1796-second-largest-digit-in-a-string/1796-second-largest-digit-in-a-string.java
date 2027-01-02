class Solution {
    public int secondHighest(String str) {
        int n = str.length();
        List<Integer> digitList = new ArrayList<>();
        for(char ch : str.toCharArray()){
            if(Character.isDigit(ch)){
                digitList.add(ch - '0');
            }
        }
        int f1 = -1;
        int f2 = -1;
        for(int num : digitList){
            if(num > f1){
                f2 = f1;
                f1 = num;
            }else if(num < f1 && num > f2){
                f2 = num;
            }
        }
        return f2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna