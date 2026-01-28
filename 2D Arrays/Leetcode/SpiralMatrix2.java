import java.util.*;
public class SpiralMatrix2 {
    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println(spiralOrder(matrix));
    }

    public static List<Integer> spiralOrder(int matrix[][]){
        List <Integer> list = new ArrayList<>();
        int startRow = 0;
        int endRow = matrix.length-1;
        int startCol=0;
        int endCol = matrix[0].length-1;
        
        while(startCol<=endCol && startRow<=endRow){
            for(int j=startCol;j<=endCol;j++){
                list.add(matrix[startRow][j]);
            }

            for(int j=startRow+1;j<=endRow;j++){
                list.add(matrix[j][endCol]);
            }
            
            for(int j=endCol-1;j>=startRow;j--){
                if(startRow==endRow){
                    break;
                }
                list.add(matrix[endRow][j]);
            }
            
            for(int j=endRow-1;j>=startRow+1;j--){
                if(startCol==endCol){
                    break;
                }
                list.add(matrix[j][startCol]);
            }

            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }
        return list;
    }
}
