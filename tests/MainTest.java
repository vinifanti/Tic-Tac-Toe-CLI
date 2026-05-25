import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

public class MainTest {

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

    static String runMain(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        System.setIn(originalIn);
        System.setOut(originalOut);
        return out.toString();
    }

    public static void main(String[] args) {
        testSolicitaNomes();
        testNomesApareceNoJogo();
        testJogoCompleto();
        testEncerraComAtesMais();

        System.out.println("\nResultado: " + passed + " passou, " + failed + " falhou.");
    }

    // Verifica que Main solicita os nomes dos dois jogadores
    static void testSolicitaNomes() {
        // X:1,5,9  O:2,3  -> X vence
        String input = "Alice\nBob\n1\n2\n5\n3\n9\nn\n";
        String output = runMain(input);
        assert_("Solicita nome do jogador 1", output.contains("jogador 1"));
        assert_("Solicita nome do jogador 2", output.contains("jogador 2"));
    }

    // Verifica que os nomes informados são usados durante o jogo
    static void testNomesApareceNoJogo() {
        String input = "Carlos\nDiana\n1\n2\n5\n3\n9\nn\n";
        String output = runMain(input);
        assert_("Nome do jogador 1 aparece no jogo", output.contains("Carlos"));
        assert_("Nome do jogador 2 aparece no jogo", output.contains("Diana"));
    }

    // Fluxo completo: Main inicializa, jogo roda e termina corretamente
    static void testJogoCompleto() {
        // X:1,5,9  O:2,3  -> X vence
        String input = "Ana\nPedro\n1\n2\n5\n3\n9\nn\n";
        String output = runMain(input);
        assert_("Jogo termina com vencedor", output.contains("venceu!"));
    }

    // Verifica que o programa encerra normalmente após resposta "n"
    static void testEncerraComAtesMais() {
        String input = "Ana\nPedro\n1\n2\n5\n3\n9\nn\n";
        String output = runMain(input);
        assert_("Exibe mensagem de encerramento", output.contains("Até mais!"));
    }
}
