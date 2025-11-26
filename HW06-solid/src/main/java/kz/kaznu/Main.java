package kz.kaznu;

import kz.kaznu.atm.ATM;
import kz.kaznu.atm.ATMImpl;
import kz.kaznu.money.Cell;
import kz.kaznu.money.Denomination;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Denomination d100 = new Denomination(100);
        Denomination d200 = new Denomination(200);
        Denomination d500 = new Denomination(500);
        Denomination d1000 = new Denomination(1000);

        ATM atm = new ATMImpl(Arrays.asList(
                new Cell(d100, 10),
                new Cell(d200, 5),
                new Cell(d500, 2),
                new Cell(d1000, 1)
        ));

        System.out.println("Баланс: " + atm.getTotalBalance());
        System.out.println("Выдаю 2700: " + atm.withdraw(2700));
        System.out.println("Баланс: " + atm.getTotalBalance());
    }
}
