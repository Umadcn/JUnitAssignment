package hexawareJunitPractice.PracticeJunit;

public class Bank {

	private int balance;
	private String accountNo;
	private String name;
	private String email;

	public Bank(int balance, String accountNo, String name, String email) {
		if (balance < 1500) {
			throw new IllegalArgumentException("Minimum balance should be 1500");
		}
		this.balance = balance;
		this.accountNo = accountNo;
		this.name = name;
		this.email = email;
	}


	public Bank() {
		// TODO Auto-generated constructor stub
	}


	public int getBalance() {
		return balance;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public void deposit(int amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Invalid deposit amount");
		}
		balance += amount;
	}

	public void withdraw(int amount) {
		if (amount <= 0 || balance - amount < 1500) {
			throw new IllegalArgumentException("Insufficient balance");
		}
		balance -= amount;
	}

	@Override
	public String toString() {
		return "AccountNo: " + accountNo + ", Name: " + name + ", Balance: " + balance;
	}
}
