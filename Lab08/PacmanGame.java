import java.util.Random;
import java.util.Scanner;

/**1
 * PacmanGame: contains main(), creates the GameBoard, Pacman, Ghost and Food
 * objects (Ghost and Food are created inside GameBoard), runs the game loop
 * and handles keyboard input.
 *
 * Controls: W/A/S/D then Enter to move, Q then Enter to quit.
 */
public class PacmanGame {
    private static final String RUNNING = "RUNNING";
    private static final String WON = "WON - You ate all the food!";
    private static final String GAME_OVER = "GAME OVER - A ghost caught you!";
    private static final String QUIT = "QUIT - You left the game.";

    private final Scanner scanner;
    private final Pacman pacman;
    private final GameBoard board;

    public PacmanGame(Scanner scanner, double ghostChaseChance) {
        this.scanner = scanner;
        this.pacman = new Pacman(0, 0);   // real start position is set by GameBoard
        this.board = new GameBoard(pacman, ghostChaseChance, new Random());
    }

    public void run() {
        String state = RUNNING;
        String message = "Move: U/D/L/R + Enter | Quit: Q + Enter";
        board.display(state, message);

        while (state.equals(RUNNING)) {
            System.out.print("Your move > ");
            if (!scanner.hasNextLine()) {      // input closed
                state = QUIT;
                break;
            }
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                continue;
            }
            char command = input.charAt(0);

            if (command == 'Q') {
                state = QUIT;
                break;
            }
            if (command != 'U' && command != 'D' && command != 'L' && command != 'R') {
                board.display(state, "Invalid command! Use W/A/S/D or Q.");
                continue;
            }

            // 1) Pacman moves
            boolean moved = pacman.move(command, board);
            message = moved ? "" : "A wall is in the way!";

            if (board.isPacmanCaught()) {            // Pacman walked into a ghost
                state = GAME_OVER;
            } else if (board.remainingFood() == 0) { // all food eaten
                state = WON;
            } else {
                // 2) Ghosts move
                for (Ghost g : board.getGhosts()) {
                    g.move(board, pacman);
                }
                if (board.isPacmanCaught()) {        // a ghost walked into Pacman
                    state = GAME_OVER;
                }
            }

            board.display(state, message);
        }

        if (state.equals(QUIT)) {
            board.display(state, "");
        }
        System.out.println("Final score: " + pacman.getScore());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PACMAN (CLI) ===");
        System.out.println("Choose difficulty:");
        System.out.println("  1) Easy   (ghosts mostly wander)");
        System.out.println("  2) Normal (ghosts chase sometimes)");
        System.out.println("  3) Hard   (ghosts chase often)");
        System.out.print("Enter 1, 2 or 3: ");

        double chaseChance = 0.5;
        if (scanner.hasNextLine()) {
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) chaseChance = 0.25;
            else if (choice.equals("3")) chaseChance = 0.8;
        }

        PacmanGame game = new PacmanGame(scanner, chaseChance);
        game.run();
        scanner.close();
    }
}