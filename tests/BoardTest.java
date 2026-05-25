public class BoardTest {

    static int passed = 0;
    static int failed = 0;

    static void assert_(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        testValidMove();
        testInvalidMoveOutOfRange();
        testInvalidMoveOccupied();
        testNotFullInitially();
        testIsFull();
        testWinRow1();
        testWinRow2();
        testWinRow3();
        testWinCol1();
        testWinCol2();
        testWinCol3();
        testWinDiagMain();
        testWinDiagAnti();
        testNoFalseWinner();
        testDraw();

        System.out.println("\nResultado: " + passed + " passou, " + failed + " falhou.");
    }

    // --- isValidMove ---

    static void testValidMove() {
        Board b = new Board();
        assert_("Célula 1 válida em tabuleiro vazio", b.isValidMove(1));
        assert_("Célula 9 válida em tabuleiro vazio", b.isValidMove(9));
    }

    static void testInvalidMoveOutOfRange() {
        Board b = new Board();
        assert_("Posição 0 inválida", !b.isValidMove(0));
        assert_("Posição 10 inválida", !b.isValidMove(10));
    }

    static void testInvalidMoveOccupied() {
        Board b = new Board();
        b.placeSymbol(5, 'X');
        assert_("Célula ocupada rejeitada", !b.isValidMove(5));
    }

    // --- isFull ---

    static void testNotFullInitially() {
        Board b = new Board();
        assert_("Tabuleiro vazio não está cheio", !b.isFull());
    }

    static void testIsFull() {
        Board b = new Board();
        for (int i = 1; i <= 9; i++) b.placeSymbol(i, i % 2 == 0 ? 'O' : 'X');
        assert_("Tabuleiro cheio detectado", b.isFull());
    }

    // --- hasWinner: 3 linhas ---

    static void testWinRow1() {
        Board b = new Board();
        b.placeSymbol(1, 'X'); b.placeSymbol(2, 'X'); b.placeSymbol(3, 'X');
        assert_("Vitória linha 1", b.hasWinner('X'));
    }

    static void testWinRow2() {
        Board b = new Board();
        b.placeSymbol(4, 'X'); b.placeSymbol(5, 'X'); b.placeSymbol(6, 'X');
        assert_("Vitória linha 2", b.hasWinner('X'));
    }

    static void testWinRow3() {
        Board b = new Board();
        b.placeSymbol(7, 'X'); b.placeSymbol(8, 'X'); b.placeSymbol(9, 'X');
        assert_("Vitória linha 3", b.hasWinner('X'));
    }

    // --- hasWinner: 3 colunas ---

    static void testWinCol1() {
        Board b = new Board();
        b.placeSymbol(1, 'O'); b.placeSymbol(4, 'O'); b.placeSymbol(7, 'O');
        assert_("Vitória coluna 1", b.hasWinner('O'));
    }

    static void testWinCol2() {
        Board b = new Board();
        b.placeSymbol(2, 'O'); b.placeSymbol(5, 'O'); b.placeSymbol(8, 'O');
        assert_("Vitória coluna 2", b.hasWinner('O'));
    }

    static void testWinCol3() {
        Board b = new Board();
        b.placeSymbol(3, 'O'); b.placeSymbol(6, 'O'); b.placeSymbol(9, 'O');
        assert_("Vitória coluna 3", b.hasWinner('O'));
    }

    // --- hasWinner: 2 diagonais ---

    static void testWinDiagMain() {
        Board b = new Board();
        b.placeSymbol(1, 'X'); b.placeSymbol(5, 'X'); b.placeSymbol(9, 'X');
        assert_("Vitória diagonal principal", b.hasWinner('X'));
    }

    static void testWinDiagAnti() {
        Board b = new Board();
        b.placeSymbol(3, 'X'); b.placeSymbol(5, 'X'); b.placeSymbol(7, 'X');
        assert_("Vitória diagonal anti", b.hasWinner('X'));
    }

    // --- sem falso vencedor ---

    static void testNoFalseWinner() {
        Board b = new Board();
        b.placeSymbol(1, 'X'); b.placeSymbol(2, 'O'); b.placeSymbol(3, 'X');
        assert_("Sem vencedor falso", !b.hasWinner('X') && !b.hasWinner('O'));
    }

    // --- empate ---

    static void testDraw() {
        Board b = new Board();
        // X O X / O X O / O X O  — empate sem vencedor
        char[] moves = {'X','O','X','O','X','O','O','X','O'};
        for (int i = 0; i < 9; i++) b.placeSymbol(i + 1, moves[i]);
        assert_("Empate: tabuleiro cheio", b.isFull());
        assert_("Empate: sem vencedor X", !b.hasWinner('X'));
        assert_("Empate: sem vencedor O", !b.hasWinner('O'));
    }
}
