package Practice;
public class q1_2 {
   //  Que 1
    public static void keyCount(int matrix[][], int key) {
        int count = 0;
        int m = matrix.length;
        int n = matrix[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == key) {
                    count += 1;
                }
            }
        }
        System.out.println("There are " + count + " " + key + "in the matrix.");
    }
    // Question 2
    public static void secondSum(int matrix[][]) {
        int sum=0;
        int n=matrix[0].length;
        for(int j=0;j<n;j++){
            sum+=matrix[1][j];
        }
        System.out.println("Sum of 2nd row elements is : "+sum);
        return ;
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 7, 2, 7, 4 },
                { 3, 7, 5, 7 },
                { 7, 6, 1, 8 }
        };
        int key = 7;
        keyCount(matrix, key);
        secondSum(matrix);
    }
}