class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        
       
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(la, bc);

        long low = 1;
        long high = 2_000_000_000L;
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            
            
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / ac) - (mid / bc)
                       + (mid / abc);
            
            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        
        return (int) low;
    }
    

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
    
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
        
