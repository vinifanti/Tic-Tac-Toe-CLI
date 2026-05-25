public class PlayerTest {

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
        testPlayerX();
        testPlayerO();

        System.out.println("\nResultado: " + passed + " passou, " + failed + " falhou.");
    }

    static void testPlayerX() {
        Player p = new Player("Alice", 'X');
        assert_("Nome correto", p.getName().equals("Alice"));
        assert_("Símbolo X correto", p.getSymbol() == 'X');
    }

    static void testPlayerO() {
        Player p = new Player("Bob", 'O');
        assert_("Nome correto", p.getName().equals("Bob"));
        assert_("Símbolo O correto", p.getSymbol() == 'O');
    }
}
