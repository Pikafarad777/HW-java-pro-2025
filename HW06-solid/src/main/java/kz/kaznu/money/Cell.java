package kz.kaznu.money;

public class Cell {
    private final Denomination denom;
    private int count;

    public Cell(Denomination denom, int initialCount) {
        this.denom = denom;
        this.count = initialCount;
    }

    public Denomination getDenomination() {
        return denom;
    }

    public int getCount() {
        return count;
    }

    public int getBalance() {
        return denom.getValue() * count;
    }

    public void add(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        this.count += amount;
    }

    public boolean take(int number) {
        if (number <= 0 || number > count) return false;
        count -= number;
        return true;
    }
}
