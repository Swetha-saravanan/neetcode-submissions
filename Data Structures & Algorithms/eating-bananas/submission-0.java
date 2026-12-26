class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for(int pile : piles) {
            right = Math.max(right, pile);
        }

        while(left < right) {
            long totalHours = 0;
            int mid = left + (right - left)/2;
            for(int pile : piles) {
                totalHours += (long)Math.ceil((double)pile/mid);
            }

            if(totalHours > h) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
