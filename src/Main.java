import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome do jogador 1 (X): ");
        String player1 = scanner.nextLine().trim();

        System.out.print("Nome do jogador 2 (O): ");
        String player2 = scanner.nextLine().trim();

        new Game(player1, player2, scanner).start();
        scanner.close();
    }
}