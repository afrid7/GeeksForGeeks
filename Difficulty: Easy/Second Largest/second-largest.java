class Solution {
    public int getSecondLargest(int[] arr) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max1) {
                max2 = max1;
                max1 = arr[i];
            }
            else if (arr[i] > max2 && arr[i] != max1) {
                max2 = arr[i];
            }
        }

        if (max2 == Long.MIN_VALUE) {
            return -1;
        }

        return (int) max2;
    }
}