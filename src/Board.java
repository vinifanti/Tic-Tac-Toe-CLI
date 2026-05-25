public class Board {

    private final char[] cells;
    private static final char EMPTY = '-';

    public Board() {
        cells = new char[9];
        for (int i = 0; i < 9; i++) cells[i] = EMPTY;
    }

    public boolean isValidMove(int position) {
        return position >= 1 && position <= 9 && cells[position - 1] == EMPTY;
    }

    public void placeSymbol(int position, char symbol) {
        cells[position - 1] = symbol;
    }

    public boolean isFull() {
        for (char c : cells) if (c == EMPTY) return false;
        return true;
    }

    public boolean hasWinner(char symbol) {
        int[][] winning = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };
        for (int[] combo : winning) {
            if (cells[combo[0]] == symbol &&
                cells[combo[1]] == symbol &&
                cells[combo[2]] == symbol) return true;
        }
        return false;
    }

    public void print() {
        for (int i = 0; i < 9; i++) {
            System.out.print(" " + cells[i]);
            if ((i + 1) % 3 == 0) System.out.println();
            else System.out.print(" |");
        }
    }
}