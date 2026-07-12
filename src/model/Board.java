package model;

import java.util.List;

public class Board {

    private final List<List<Space>> spaces;

    public Board(final List<List<Space>> spaces) {
        this.spaces = spaces;
    }

    public List<List<Space>> getSpaces() {
        return spaces;
    }

    private Space spaceAt(final int row, final int col) {
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            throw new IllegalArgumentException("Linha e coluna devem estar entre 0 e 8");
        }
        return spaces.get(row).get(col);
    }

    public void changeValue(final int row, final int col, final int value) {
        if (value < 1 || value > 9) {
            throw new IllegalArgumentException("O valor deve estar entre 1 e 9");
        }
        var space = spaceAt(row, col);
        if (space.isFixed()) {
            throw new IllegalArgumentException("A posição [%d,%d] é fixa e não pode ser alterada".formatted(row, col));
        }
        space.setActual(value);
        space.getNotes().clear();
    }

    public void clearValue(final int row, final int col) {
        var space = spaceAt(row, col);
        if (space.isFixed()) {
            throw new IllegalArgumentException("A posição [%d,%d] é fixa e não pode ser removida".formatted(row, col));
        }
        space.clearSpace();
    }

    public void addNote(final int row, final int col, final int value) {
        if (value < 1 || value > 9) {
            throw new IllegalArgumentException("O valor deve estar entre 1 e 9");
        }
        var space = spaceAt(row, col);
        if (space.isFixed() || space.getActual() != null) {
            throw new IllegalArgumentException("Não é possível anotar em uma posição fixa ou já preenchida");
        }
        space.getNotes().add(value);
    }

    public void removeNote(final int row, final int col, final int value) {
        var space = spaceAt(row, col);
        if (space.isFixed() || space.getActual() != null) {
            throw new IllegalArgumentException("Não é possível anotar em uma posição fixa ou já preenchida");
        }
        space.getNotes().remove(value);
    }

    public void reset() {
        spaces.forEach(line -> line.forEach(space -> {
            if (!space.isFixed()) {
                space.clearSpace();
            }
        }));
    }

    public GameStatusEnum getStatus() {
        boolean anyFilled = spaces.stream()
                .flatMap(List::stream)
                .anyMatch(space -> !space.isFixed() && space.getActual() != null);
        if (!anyFilled) {
            return GameStatusEnum.NON_STARTED;
        }
        boolean allFilled = spaces.stream()
                .flatMap(List::stream)
                .allMatch(space -> space.getActual() != null);
        return allFilled ? GameStatusEnum.COMPLETE : GameStatusEnum.INCOMPLETE;
    }

    public boolean hasErrors() {
        return spaces.stream()
                .flatMap(List::stream)
                .anyMatch(space -> space.getActual() != null && !space.isCorrect());
    }

    public boolean gameIsFinished() {
        return getStatus() == GameStatusEnum.COMPLETE && !hasErrors();
    }
}
