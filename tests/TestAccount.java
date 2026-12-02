import com.eduardo.fincontrol.*;
public class TestAccount {
    static void rejects(Runnable r) {
        try { r.run(); throw new AssertionError("Accepted invalid value"); }
        catch (IllegalArgumentException expected) { }
    }
    static void check(boolean condition) { if (!condition) throw new AssertionError(); }
    public static void main(String[] args) {
        Account a = new CheckingAccount(1, "A", 100), b = new SavingsAccount(2, "B", 100);
        rejects(() -> a.deposit(Double.NaN));
        rejects(() -> a.withdraw(Double.POSITIVE_INFINITY));
        rejects(() -> a.transferTo(a, 10));
        rejects(() -> a.transferTo(b, -1));
        rejects(() -> new CheckingAccount(3, "C", Double.NaN));
        rejects(() -> new CheckingAccount(3, "C", -501));
        rejects(() -> new SavingsAccount(3, "C", -1));
        a.transferTo(b, 10);
        check(a.getBalance() == 90 && b.getBalance() == 110);
        rejects(() -> b.withdraw(111));
        check(b.getBalance() == 110);
        rejects(() -> ((SavingsAccount)b).applyMonthlyInterest(Double.NaN));
        a.withdraw(100);
        check(new CheckingAccount(1, "A", a.getBalance()).getBalance() == -10);
        System.out.println("Account regression tests passed");
    }
}
