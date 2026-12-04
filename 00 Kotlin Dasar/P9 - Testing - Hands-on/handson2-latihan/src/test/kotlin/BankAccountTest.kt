import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BankAccountTest {
    @Test
    fun testDeposit() {
        val account = BankAccount(100.0)
        account.deposit(50.0)
        assertEquals(150.0, account.balance)
    }

    @Test
    fun testWithdrawSufficientBalance() {
        val account = BankAccount(100.0)
        account.withdraw(40.0)
        assertEquals(60.0, account.balance)
    }

    @Test
    fun testWithdrawInsufficientBalance() {
        val account = BankAccount(50.0)
        assertThrows<InsufficientFundsException> { account.withdraw(100.0) }
        assertEquals(50.0, account.balance)
    }
}
