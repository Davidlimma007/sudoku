import model.Board;
import model.Space;
import util.BoardTemplate;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static Board board;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMainMenu();
            int option = readInt("Escolha uma opção: ");
            switch (option) {
                case 1 -> startGame();
                case 0 -> {
                    running = false;
                    System.out.println("Até logo!");
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("""

                ==== SUDOKU ====
                1 - Iniciar um novo jogo
                0 - Sair
                """);
    }

    private static void startGame() {
        board = new Board(BoardTemplate.initialSpaces());
        System.out.println("Jogo iniciado! Boa sorte.");
        viewGame();
        gameMenu();
    }

    private static void gameMenu() {
        boolean inGame = true;
        while (inGame) {
            printGameMenu();
            int option = readInt("Escolha uma opção: ");
            switch (option) {
                case 1 -> insertNumber();
                case 2 -> removeNumber();
                case 3 -> viewGame();
                case 4 -> viewStatus();
                case 5 -> clearGame();
                case 6 -> {
                    if (finishGame()) {
                        inGame = false;
                    }
                }
                case 7 -> insertNote();
                case 8 -> removeNote();
                case 0 -> inGame = false;
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void printGameMenu() {
        System.out.println("""

                ==== JOGO EM ANDAMENTO ====
                1 - Colocar um novo número
                2 - Remover um número
                3 - Verificar jogo
                4 - Verificar status do jogo
                5 - Limpar
                6 - Finalizar o jogo
                7 - Colocar número de rascunho
                8 - Remover número de rascunho
                0 - Voltar ao menu inicial
                """);
    }

    private static void insertNumber() {
        int row = readInt("Linha (0-8): ");
        int col = readInt("Coluna (0-8): ");
        int value = readInt("Valor (1-9): ");
        try {
            board.changeValue(row, col, value);
            System.out.println("Número inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void removeNumber() {
        int row = readInt("Linha (0-8): ");
        int col = readInt("Coluna (0-8): ");
        try {
            board.clearValue(row, col);
            System.out.println("Número removido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void insertNote() {
        int row = readInt("Linha (0-8): ");
        int col = readInt("Coluna (0-8): ");
        int value = readInt("Valor do rascunho (1-9): ");
        try {
            board.addNote(row, col, value);
            System.out.println("Rascunho adicionado!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void removeNote() {
        int row = readInt("Linha (0-8): ");
        int col = readInt("Coluna (0-8): ");
        int value = readInt("Valor do rascunho a remover (1-9): ");
        try {
            board.removeNote(row, col, value);
            System.out.println("Rascunho removido!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void viewGame() {
        printBoard();
    }

    private static void viewStatus() {
        System.out.println("Status atual: " + board.getStatus().getLabel());
        if (board.hasErrors()) {
            System.out.println("O jogo contém números incorretos.");
        }
    }

    private static void clearGame() {
        System.out.print("Tem certeza que deseja limpar todos os números informados? (s/n): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("s")) {
            board.reset();
            System.out.println("Jogo limpo!");
        }
    }

    private static boolean finishGame() {
        if (board.gameIsFinished()) {
            printBoard();
            System.out.println("Parabéns! Você concluiu o jogo com sucesso!");
            return true;
        } else if (board.hasErrors()) {
            System.out.println("O jogo tem números incorretos, verifique e ajuste antes de finalizar.");
        } else {
            System.out.println("O jogo ainda está incompleto.");
        }
        return false;
    }

    private static void printBoard() {
        var spaces = board.getSpaces();
        String separator = "+-------+-------+-------+";
        System.out.println(separator);
        for (int row = 0; row < 9; row++) {
            StringBuilder sb = new StringBuilder("|");
            for (int col = 0; col < 9; col++) {
                Space space = spaces.get(row).get(col);
                Integer actual = space.getActual();
                String value = actual == null ? "." : String.valueOf(actual);
                sb.append(" ").append(value);
                if ((col + 1) % 3 == 0) {
                    sb.append(" |");
                }
            }
            System.out.println(sb);
            if ((row + 1) % 3 == 0) {
                System.out.println(separator);
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, informe um número.");
            }
        }
    }
}
