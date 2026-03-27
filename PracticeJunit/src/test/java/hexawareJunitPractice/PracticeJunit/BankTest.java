package hexawareJunitPractice.PracticeJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankTest {

    @Test
    void testApp() {
        assertTrue(true);
    }
    
    StudentService service = new StudentService();
	Bank bank;
//    DatabaseService db = new DatabaseService();
    
  @BeforeAll
  static void initDB() {
	  DatabaseService.connect();
  }
 
    
@BeforeEach
void setup() {
	bank = new Bank(1500, "ACC001", "John", "john@gmail.com");
    Assertions.assertTrue(bank.getBalance() >= 1500,
            "Minimum balance must be 1500");
}


@Test
void testOpenAccount() {
  Assertions.assertNotNull(bank.getAccountNo());
  Assertions.assertEquals(1500, bank.getBalance());
}

@Test
void testDeposit() {
  bank.deposit(500);
  Assertions.assertEquals(2000, bank.getBalance());
}

@Test
void testWithdraw() {
    bank.deposit(500); // Now balance = 2000
    bank.withdraw(200); // 1800 (valid)
    Assertions.assertEquals(1800, bank.getBalance());
}

@Test
void testInvalidWithdraw() {
  Assertions.assertThrows(IllegalArgumentException.class, () -> {
      bank.withdraw(1000); // violates min balance
  });
}

@AfterEach
void cleanup() {
  bank = null;
  System.out.println("🧹 Cleanup done");
}

@AfterAll
static void closeDB() {
  DatabaseService.disconnect();
}

    
}

