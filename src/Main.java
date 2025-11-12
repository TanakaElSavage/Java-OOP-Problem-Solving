public class Main{
    public static void main(String[] args){
        int [][] matrix = new int [4][3];
        for(int i= 0;i<matrix.length;i++){
            for(int j=0; j<matrix[i].length;j++){
                matrix[i][j]= (int)(Math.random()*10);
            }
        }

        System.out.println("====Original matrix===");
        for(int i= 0;i<matrix.length;i++){
            for(int j=0; j<matrix[i].length;j++){
                System.out.print("\t"+matrix[i][j]);
            }
            System.out.println();
        }

        Matrices m= new Matrices();
        int [][] transpose= m.transposeMatrix(matrix);
        System.out.println("\n===Transposed Matrix===");
        for(int i= 0;i<transpose.length;i++){
            for(int j=0; j<transpose[i].length;j++){
                System.out.print("\t"+transpose[i][j]);
            }
            System.out.println();
        }

    }
}