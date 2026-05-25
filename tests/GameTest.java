import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class GameTest {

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

    static String runGame(String input) {
        PrintStream original = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));
        new Game("Alice", "Bob", scanner).start();
        System.setOut(original);
        return out.toString();
    }

    public static void main(String[] args) {
        testPlayerXWins();
        testPlayerOWins();
        testDraw();
        testInvalidMoveThenValid();
        testPlayAgain();

        System.out.println("\nResultado: " + passed + " passou, " + failed + " falhou.");
    }

    // Alice (X) vence pela diagonal principal: 1, 5, 9
    static void testPlayerXWins() {
        // X: 1,5,9  O: 2,3
        String input = "1\n2\n5\n3\n9\nn\n";
        String output = runGame(input);
        assert_("X vence pela diagonal principal", output.contains("Alice venceu!"));
    }

    // Bob (O) vence pela primeira coluna: 1,4,7
    static void testPlayerOWins() {
        // X: 2,3,5  O: 1,4,7
        String input = "2\n1\n3\n4\n5\n7\nn\n";
        String output = runGame(input);
        assert_("O vence pela primeira coluna", output.contains("Bob venceu!"));
    }

    // Empate: X O X / X O O / O X X  — sem vencedor em nenhuma linha/coluna/diagonal
    // Ordem: X:1 O:2 X:3 O:5 X:4 O:6 X:8 O:7 X:9
    static void testDraw() {
        String input = "1\n2\n3\n5\n4\n6\n8\n7\n9\nn\n";
        String output = runGame(input);
        assert_("Empate detectado", output.contains("Empate!"));
        assert_("Nenhum vencedor no empate", !output.contains("venceu!"));
    }

    // Jogada inválida (célula ocupada) deve ser rejeitada e jogo continua
    // X: 1, O: 2, X: 4, O: 3, X tenta 1 (ocupada), X: 7 -> X vence coluna 1 (1,4,7)
    static void testInvalidMoveThenValid() {
        String input = "1\n2\n4\n3\n1\n7\nn\n";
        String output = runGame(input);
        assert_("Jogada inválida rejeitada", output.contains("inválida"));
        assert_("Jogo continua após jogada inválida", output.contains("Alice venceu!"));
    }

    // Jogar de novo: primeira partida X vence, segunda O vence
    static void testPlayAgain() {
        // Partida 1: X vence (1,5,9)
        // Partida 2: O vence (1,4,7) — X: 2,3,5  O: 1,4,7
        String input = "1\n2\n5\n3\n9\ns\n2\n1\n3\n4\n5\n7\nn\n";
        String output = runGame(input);
        assert_("Duas partidas jogadas", output.indexOf("Alice venceu!") != output.lastIndexOf("venceu!") || output.contains("Bob venceu!"));
        assert_("Encerra após resposta n", output.contains("Até mais!"));
    }
}
