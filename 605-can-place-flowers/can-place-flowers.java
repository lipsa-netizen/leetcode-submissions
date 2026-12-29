class Solution {
    private int getValue(int[] flowerbed, int i) {
        if (i < 0 || i >= flowerbed.length) {
            return 0;
        }
        return flowerbed[i];
    }
    public boolean canPlaceFlowers(int[] arr, int n) {
        int count = 0, pre = -1, next = 1;
        for (int i = 0; i < arr.length ; i++, pre++, next++) {
            int preValue = getValue(arr, pre);
            int currentValue = getValue(arr, i);
            int nextValue = getValue(arr, next);

            if ((preValue + currentValue + nextValue) == 0) {
                arr[i] = 1;
                count++;
            }
        }
        return count >= n;
    }
}

// class Solution {
//     public boolean canPlaceFlowers(int[] flowerbed, int n) {
        // int count = 0, pre = -1, next = 1;
        // for (int i = 0; i < flowerbed.length ; i++, pre++, next++) {
        //     int preValue = getValue(flowerbed, pre);
        //     int currentValue = getValue(flowerbed, i);
        //     int nextValue = getValue(flowerbed, next);

        //     if ((preValue + currentValue + nextValue) == 0) {
        //         flowerbed[i] = 1;
        //         count++;
        //     }
        // }
        // return count >= n;
//     }

    
