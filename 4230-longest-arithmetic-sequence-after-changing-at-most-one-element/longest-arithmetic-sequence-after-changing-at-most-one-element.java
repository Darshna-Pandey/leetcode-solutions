class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        
        int[] pre = new int[n];
        
        int[] suf = new int[n];

        Arrays.fill(pre, 2);
        Arrays.fill(suf, 2);
        pre[0] = 1;
        suf[n - 1] = 1;

        int ans = 2;

        
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                pre[i] = pre[i - 1] + 1;
            }
            ans = Math.max(ans, pre[i]);
        }

        
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
            }
            ans = Math.max(ans, suf[i]);
        }

        
        for (int i = 0; i < n; i++) {
            
            if (i > 0) {
                ans = Math.max(ans, pre[i - 1] + 1);
            }
           
            if (i < n - 1) {
                ans = Math.max(ans, suf[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int step = diff / 2;
                    int len = 3; 
                    if (i > 1 && nums[i - 1] - nums[i - 2] == step) {
                        len += pre[i - 1] - 1;
                    }
                    
                    if (i < n - 2 && nums[i + 2] - nums[i + 1] == step) {
                        len += suf[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
