package Practice;

public class Transpose {
    public static void transpose(int matrix[][]) {
        int m = matrix.length;
        int  n = matrix[0].length;
        int newMatrix[][]= new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                newMatrix[i][j]=matrix[j][i];
            }
        }
        ShowMatrix(newMatrix);
        return ;
    }
    public static void SquareTarsnpose(int matrix[][]){
        int n=matrix.length;
        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        ShowMatrix(matrix);
        return ;
    }

    public static void ShowMatrix(int matrix[][]){
        int m = matrix.length;
        int  n = matrix[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int matrix[][] = { { 7, 2, 7, 4 },
                           { 3, 7, 5, 7 },
                           { 7, 6, 1, 8 } };
        System.out.println("Original Matrix : ");
        ShowMatrix(matrix);
        System.out.println("Martix after Transpose : ");
        transpose(matrix); 
        int sqmatrix[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        }; 
        System.out.println("Original Square Matrix : ");
        ShowMatrix(sqmatrix);
        System.out.println("Square Martix after Transpose : ");
        SquareTarsnpose(sqmatrix);      
    }
}
