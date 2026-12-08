package Arrays;

public class Leet14_48_rotateImage {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < i; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for(int i = 0; i < n; i++){
            int stcl = 0 , endcl = n - 1;
            while(stcl < endcl){
                int temp = matrix[i][stcl];
                matrix[i][stcl] = matrix[i][endcl];
                matrix[i][endcl] = temp;
                stcl++;
                endcl--;
            }
        }
    }

    public void rotate2(int[][] matrix) {
        int n = matrix.length;
        int[][] arr = new int[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = matrix[n-1-j][i];
            }
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                matrix[i][j] = arr[i][j];
            }
        }
    }
}
