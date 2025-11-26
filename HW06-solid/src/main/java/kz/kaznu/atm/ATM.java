package kz.kaznu.atm;


import kz.kaznu.money.Denomination;
import java.util.Map;

public interface ATM {
    void deposit(Denomination denom, int count);
    Map<Denomination, Integer> withdraw(int amount);
    int getTotalBalance();
    Map<Denomination, Integer> snapshotCells();
}
