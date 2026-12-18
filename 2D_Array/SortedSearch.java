public class SortedSearch {
    public static void shortedsearch(int matrix[][], int key) {
        int m = matrix.length;
        int n = matrix[0].length - 1;
        int i = 0;
        while (i <= n && i <= m-1) {
            if (key > matrix[i][n]) {
                i += 1;
            } else if (key < matrix[i][n]) {
                n -= 1;
            } else {
                System.out.println(key + " found at index : [" + i + "," + n + "]");
                return;
            }
        }
        System.out.println(key+" Not Found in the matrix");
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 4, 7, 11 },
                { 2, 5, 8, 12 },
                { 3, 6, 9, 16 },
                { 10, 13, 14, 17 }
        };
        shortedsearch(matrix,17);
    }
}
