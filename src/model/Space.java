package model;

import java.util.Set;
import java.util.TreeSet;

public class Space {

    private final int expected;
    private final boolean fixed;
    private Integer actual;
    private final Set<Integer> notes;

    public Space(final int expected, final boolean fixed) {
        this.expected = expected;
        this.fixed = fixed;
        this.notes = new TreeSet<>();
        if (fixed) {
            this.actual = expected;
        }
    }

    public int getExpected() {
        return expected;
    }

    public boolean isFixed() {
        return fixed;
    }

    public Integer getActual() {
        return actual;
    }

    public void setActual(final Integer actual) {
        this.actual = actual;
    }

    public Set<Integer> getNotes() {
        return notes;
    }

    public boolean isCorrect() {
        return actual != null && actual.equals(expected);
    }

    public void clearSpace() {
        if (fixed) {
            throw new IllegalStateException("Não é possível limpar uma posição fixa do jogo");
        }
        actual = null;
        notes.clear();
    }
}
