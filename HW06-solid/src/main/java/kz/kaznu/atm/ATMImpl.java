package kz.kaznu.atm;



import kz.kaznu.exception.AtmException;
import kz.kaznu.exception.CannotDispenseException;
import kz.kaznu.exception.InsufficientFundsException;
import kz.kaznu.money.Cell;
import kz.kaznu.money.Denomination;

import java.util.*;
import java.util.stream.Collectors;

public class ATMImpl implements ATM {

    private final Map<Integer, Cell> cells = new TreeMap<>();

    public ATMImpl(Collection<Cell> initialCells) {
        for (Cell c : initialCells) {
            cells.put(c.getDenomination().getValue(), c);
        }
    }

    private void ensureCell(Denomination denom) {
        cells.computeIfAbsent(denom.getValue(), v -> new Cell(denom, 0));
    }

    @Override
    public synchronized void deposit(Denomination denom, int count) {
        if (count <= 0) throw new IllegalArgumentException("Количество должно быть > 0");
        ensureCell(denom);
        cells.get(denom.getValue()).add(count);
    }

    @Override
    public synchronized Map<Denomination, Integer> withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Сумма должна быть > 0");

        if (amount > getTotalBalance())
            throw new InsufficientFundsException("Недостаточно денег в банкомате");

        // Берём только ячейки с деньгами и сортируем по убыванию номинала
        List<Cell> sortedCells = cells.values().stream()
                .filter(c -> c.getCount() > 0)
                .sorted(Comparator.comparingInt((Cell c) -> c.getDenomination().getValue()).reversed())
                .collect(Collectors.toList());

        Map<Denomination, Integer> result = findCombination(sortedCells, amount);

        if (result == null)
            throw new CannotDispenseException("Невозможно выдать сумму такими купюрами");

        // Списываем купюры (commit)
        for (var entry : result.entrySet()) {
            Cell cell = cells.get(entry.getKey().getValue());
            boolean ok = cell.take(entry.getValue());
            if (!ok) throw new AtmException("Ошибка: рассинхрон состояния ячеек");
        }

        return result;
    }

    @Override
    public synchronized int getTotalBalance() {
        return cells.values().stream().mapToInt(Cell::getBalance).sum();
    }

    @Override
    public synchronized Map<Denomination, Integer> snapshotCells() {
        Map<Denomination, Integer> snapshot = new TreeMap<>(Comparator.comparingInt(Denomination::getValue));
        for (Cell c : cells.values()) {
            snapshot.put(c.getDenomination(), c.getCount());
        }
        return snapshot;
    }

    // ==================== Логика подбора купюр (backtracking) ====================

    private Map<Denomination, Integer> findCombination(List<Cell> cells, int target) {
        Map<Denomination, Integer> result = new HashMap<>();
        boolean success = backtrack(cells, 0, target, result);
        return success ? result : null;
    }

    private boolean backtrack(List<Cell> cells, int index, int remaining, Map<Denomination, Integer> result) {
        if (remaining == 0) return true;
        if (index >= cells.size()) return false;

        Cell cell = cells.get(index);
        int denomValue = cell.getDenomination().getValue();
        int maxPossible = Math.min(cell.getCount(), remaining / denomValue);

        for (int take = maxPossible; take >= 0; take--) {
            if (take > 0) result.put(cell.getDenomination(), take);
            int newRemaining = remaining - take * denomValue;
            if (backtrack(cells, index + 1, newRemaining, result)) {
                return true;
            }
            if (take > 0) result.remove(cell.getDenomination());
        }

        return false;
    }
}
