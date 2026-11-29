class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }

        for (Integer val : set) {
            int rev = 0;
            int num = val;
            int mul = 1;

            while (num != 0) {
                int rem = num % 10;
                rev = (rev * 10) + rem;
                num /= 10; 
            }

            if (!set.contains(rev)) {
                return val;
            }  
        }

        return -1;
    }
}