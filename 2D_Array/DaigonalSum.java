public class DaigonalSum {
    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };
        int TotalSum=0;
        int Primarysum=0;
        int n = matrix.length;
        for (int i=0;i<n;i++){
            Primarysum=Primarysum+matrix[i][i];
        }
        int secondarySum=0;
        for (int i = 0; i < n; i++) {
            secondarySum = secondarySum + matrix[i][n-i-1];
        }
        if(n%2==1){
            TotalSum=Primarysum+secondarySum-matrix[n/2][n/2];
        }
        else{
            TotalSum=Primarysum+secondarySum;
        }
        System.out.println("Total Sum of diagonals is : "+ TotalSum);
    }
}
