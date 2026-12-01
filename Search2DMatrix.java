public class Search2DMatrix {
    public static boolean staircaseSearch (int matrix[][],int key) {
    int row = 0, col =matrix[0].length-1;
    while ((row<matrix.length && col>=0)) {
        if(matrix[row][col]==key){
            System.out.println("true");
            return true;
        }
        else if (key < matrix[row][col]){
           col--; 
        }
        else{
            row++;
        }
    }
    System.out.println("false");
    return  false;
}
    public static void main(String[] args) {
        int matrix[][]={{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int key =3;
        staircaseSearch(matrix, key);
}}
