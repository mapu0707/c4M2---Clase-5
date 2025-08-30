public class App {
    public static void main(String[] args) {
        int [][] board = new int[3][]; //Array dinamico
        board[0] = new int[3];
        board[0][0] = 1;
        board[0][1] = 2;
        board[0][2] = 3;
        board[1] = new int[6];
        board[1][0] = 4;
        board[1][1] = 5;
        board[1][2] = 6;
        board[1][3] = 7;
        board[1][4] = 8;
        board[1][5] = 9;
        board[2] = new int[]{0,1,2,3,4,5,6,7,8,9};

        System.out.println();
        System.out.println(board.length);
        for (int row = 0; row < board.length; row++) {
            //System.out.println(board[i].length);
            for (int colum = 0; colum < board[row].length; colum++) {
                System.out.print(board[row][colum] + " ");
            }
            System.out.println();
        }
    }
}
