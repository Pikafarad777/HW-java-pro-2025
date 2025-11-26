package kz.kaznu.money;

import java.util.Objects;

public class Denomination {
    private final int value;

    public Denomination(int value) {
        if (value <= 0) throw new IllegalArgumentException("Denomination must be > 0");
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Denomination)) return false;
        Denomination that = (Denomination) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value + "₸";
    }
}
