package homework;

import java.util.Objects;

public final class CustomerKey {
    private final long id;
    private final long scores;

    public CustomerKey(long id, long scores) {
        this.id = id;
        this.scores = scores;
    }

    public long getId() {
        return id;
    }

    public long getScores() {
        return scores;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomerKey that = (CustomerKey) o;
        return id == that.id && scores == that.scores;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, scores);
    }

    @Override
    public String toString() {
        return "CustomerKey{id=" + id + ", scores=" + scores + '}';
    }
}
