import java.util.Scanner;
class TicTacToe {
    char[][] b = new char[3][3];
    // Constructor
    TicTacToe() {
        for(int i=0; i<3; i++)
            for(int j=0; j<3; j++)
                b[i][j] = '-';
    }
    // Display Method
    void display() {
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++)
                System.out.print(b[i][j] + " ");
            System.out.println();
        }
    }
    // Winner Checking
    boolean win(char p) {
        for(int i=0; i<3; i++) {
            if(b[i][0]==p && b[i][1]==p && b[i][2]==p)
                return true;
            if(b[0][i]==p && b[1][i]==p && b[2][i]==p)
                return true;
        }
        if(b[0][0]==p && b[1][1]==p && b[2][2]==p)
            return true;
        if(b[0][2]==p && b[1][1]==p && b[2][0]==p)
            return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicTacToe t = new TicTacToe();
        char p = 'X';
        for(int i=0; i<9; i++) {
            t.display();
            System.out.println("Player " + p);
            System.out.print("Enter row and column (0-2): ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if(r<0 || r>2 || c<0 || c>2 || t.b[r][c]!='-') {
                System.out.println("Invalid move!");
                i--;
                continue;
            }
            t.b[r][c] = p;
            if(t.win(p)) {
                t.display();
                System.out.println("Player " + p + " Wins!");
                sc.close();
                return;
            }
            if(p == 'X')
                p = 'O';
            else
                p = 'X';
        }
        t.display();
        System.out.println("Match Draw!");
        sc.close();
    }
}