import java.util.*;

public class SnakeGame {

    static final int WIDTH = 20;
    static final int HEIGHT = 10;

    static LinkedList<int[]> snake = new LinkedList<>();
    static int[] food = new int[2];

    static char direction = 'D';
    static boolean gameOver = false;
    static int score = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        snake.add(new int[]{5, 5});
        generateFood();

        while (!gameOver) {
            drawBoard();
            moveSnake();
            checkCollision();
        }

        System.out.println("Game Over! Score: " + score);
    }

    static void drawBoard() {
        char[][] board = new char[HEIGHT][WIDTH];

        for (int i = 0; i < HEIGHT; i++)
            Arrays.fill(board[i], ' ');

        // Draw snake
        for (int[] s : snake) {
            board[s[0]][s[1]] = 'O';
        }

        // Draw food
        board[food[0]][food[1]] = '*';

        // Print board
        for (int i = 0; i < WIDTH + 2; i++) System.out.print("#");
        System.out.println();

        for (int i = 0; i < HEIGHT; i++) {
            System.out.print("#");
            for (int j = 0; j < WIDTH; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println("#");
        }

        for (int i = 0; i < WIDTH + 2; i++) System.out.print("#");
        System.out.println();

        System.out.println("Score: " + score);
        System.out.print("Move (W/A/S/D): ");
    }

    static void moveSnake() {
        direction = sc.next().toUpperCase().charAt(0);

        int[] head = snake.getFirst();
        int x = head[0];
        int y = head[1];

        switch (direction) {
            case 'W': x--; break;
            case 'S': x++; break;
            case 'A': y--; break;
            case 'D': y++; break;
        }

        int[] newHead = new int[]{x, y};

        // Check if food eaten
        if (x == food[0] && y == food[1]) {
            snake.addFirst(newHead);
            score++;
            generateFood();
        } else {
            snake.addFirst(newHead);
            snake.removeLast();
        }
    }

    static void generateFood() {
        Random rand = new Random();
        food[0] = rand.nextInt(HEIGHT);
        food[1] = rand.nextInt(WIDTH);
    }

    static void checkCollision() {
        int[] head = snake.getFirst();

        // Wall collision
        if (head[0] < 0 || head[0] >= HEIGHT ||
            head[1] < 0 || head[1] >= WIDTH) {
            gameOver = true;
        }

        // Self collision
        for (int i = 1; i < snake.size(); i++) {
            if (Arrays.equals(head, snake.get(i))) {
                gameOver = true;
            }
        }
    }
}