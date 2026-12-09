class Solution {
    public int[] twoSum(int[] n, int target) {

        int i = 0;
        int j= n.length-1;;

        while (i < j) {

            int sum = n[i] + n[j];

            if (sum == target) {
                return new int[]{i + 1, j + 1};
            }
            else if (sum < target) {
                i++;
            }
            else {
                j--;
            }
        }

        return new int[]{};
    }
}