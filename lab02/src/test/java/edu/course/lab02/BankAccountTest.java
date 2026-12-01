package edu.course.lab02;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    @Test
    void successfulDepositAndWithdraw() {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        account.withdraw(30);
        assertEquals(120, account.getBalance());
    }

    @Test
    void withdrawThrowsExceptionOnOverdraft() {
        BankAccount account = new BankAccount(100);
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(150);
        });
    }

    @Test
    void constructorThrowsExceptionOnNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(-10);
        });
    }
}
