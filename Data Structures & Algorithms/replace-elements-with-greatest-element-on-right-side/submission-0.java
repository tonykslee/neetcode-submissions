class Solution {
    public int[] replaceElements(int[] arr) {
        int curr=0;
        int max = 0;

        for (int i = arr.length - 1; i >= 0; i--) {
            curr = arr[i];
            arr[i] = max;
            max = Math.max(max, curr);
            if (i == arr.length - 1) {
                arr[i] = -1;
            } 
        }
        return arr;
    }
}