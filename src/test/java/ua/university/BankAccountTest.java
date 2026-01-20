package ua.university;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void depositShouldIncreaseBalance() {
        BankAccount account = new BankAccount("dsfadasda", 100);
        account.deposit(100);
        assertEquals(200, account.getBalance());
    }
}
