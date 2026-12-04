package homework.h012;

public class T2 {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int x : arr1) {
            count[x]++;
        }

        int[] result = new int[arr1.length];
        int idx = 0;

        // 1. Элементы из arr2 в порядке arr2
        for (int x : arr2) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }

        // 2. Оставшиеся элементы по возрастанию
        for (int x = 0; x <= 1000; x++) {
            while (count[x] > 0) {
                result[idx++] = x;
                count[x]--;
            }
        }

        return result;
    }
}