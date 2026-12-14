public class array3D {
    public static void main(String[] args){
        int[][][] arr = {
            {
                {10,20,30},
                {10,40,60}
            },
            { 
                {30,50,67},
                {88,76,77}
            }
        };
        for(int i = 0;i<2;i++){
            for(int j = 0;j<2;j++){
                for(int k = 0;k<3;k++){
                    System.out.print(arr[i][j][k] + " ");

                }
                System.out.println();
                


            }
            System.out.println();
        }
        


    }
    }
    

