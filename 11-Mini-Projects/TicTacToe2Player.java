public class TicTacToe2Player {
    public static void main(String[] args) {
        char[][] board = {{'X','O','X'},{'O','X','O'},{' ',' ','X'}};
        boolean xWins = (board[0][0]=='X' && board[1][1]=='X' && board[2][2]=='X');
        System.out.println("Player X Wins Diagonal: " + xWins);
    }
}
