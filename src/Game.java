import java.util.Scanner;

public class Game {

    private final Player[] players;
    private Board board;
    private int currentIndex;
    private final Scanner scanner;

    public Game(String player1Name, String player2Name, Scanner scanner) {
        players = new Player[]{
            new Player(player1Name, 'X'),
            new Player(player2Name, 'O')
        };
        this.scanner = scanner;
    }

    public void start() {
        String playAgain;
        do {
            playRound();
            System.out.print("Jogar novamente? (s/n): ");
            playAgain = scanner.nextLine().trim().toLowerCase();
        } while (playAgain.equals("s"));

        System.out.println("Até mais!");
    }

    private void playRound() {
        board = new Board();
        currentIndex = 0;

        while (true) {
            board.print();
            Player current = players[currentIndex];

            int position = askMove(current);
            board.placeSymbol(position, current.getSymbol());

            if (board.hasWinner(current.getSymbol())) {
                board.print();
                System.out.println(current.getName() + " venceu!");
                return;
            }

            if (board.isFull()) {
                board.print();
                System.out.println("Empate!");
                return;
            }

            currentIndex = (currentIndex + 1) % 2;
        }
    }

    private int askMove(Player player) {
        while (true) {
            System.out.print(player.getName() + " (" + player.getSymbol() + ") — escolha uma célula (1-9): ");
            String input = scanner.nextLine().trim();
            try {
                int position = Integer.parseInt(input);
                if (board.isValidMove(position)) return position;
                System.out.println("Célula inválida ou já ocupada. Tente novamente.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número de 1 a 9.");
            }
        }
    }
}