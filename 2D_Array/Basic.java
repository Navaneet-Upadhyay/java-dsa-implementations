import java.util.*;
public class Basic{
    public static void search(int matrix[][],int key){
        int m=matrix.length;
        int n=matrix[0].length;
        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                if(matrix[i][j]==key){
                    System.out.println(key+" found at index: ["+i+","+j+"]");
                    return ;
                }
            }
        }
        System.out.println(key+" not found.");
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[3][3];

        System.out.println("Enter 9 elements of 3 X 3 matrics");

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=sc.nextInt();
            }
        }

        // Output
        System.out.println("Yours 3X3 matrics is : ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Enter element u wanna search : ");
        int key=sc.nextInt();
        search(matrix,key);
        sc.close();
    }
}
