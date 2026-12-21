class Solution {
    public double averageWaitingTime(int[][] customers) {
        int curr = customers[0][0];
        double timeSum = 0;
        for(int[] nums: customers) {
            curr = nums[1]+Math.max(curr, nums[0]);
            timeSum += curr-nums[0];
        }
        double average = timeSum/customers.length;
        return average;
    }
}
