class Solution {
    public int[] getConcatenation(int[] nums) {
         List<Integer> list = new ArrayList<>();
         int n = nums.length;

         for(int i = 0; i< 2*n;i++){
            list.add(nums[i%n]);
         }

         int[] newArr = new int[2*n];

         for(int i = 0; i< 2 * n; i++){
            newArr[i] = list.get(i);
         } 
        /*
        int n = nums.length;
        int[] newArr = new int[2*n];

        for(int i = 0; i< 2*n;i++){
            newArr[i] = nums[i % n];
        }
        */
        return newArr;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna