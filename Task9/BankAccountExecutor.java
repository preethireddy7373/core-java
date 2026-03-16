class BankAccountExecutor {

public static void main(String [] args) {

// double balance=BankAccount.getBalance(500.00);
// double credit=BankAccount.credit(200.00);
// double debit=BankAccount.debit(300.00);

BankAccount.credit(700.00);
double balance=BankAccount.getBalance();
System.out.println("available balance is:"+balance);

BankAccount.debit(500.00);
double balances=BankAccount.getBalance();
System.out.println("available debit balance is:"+balances);


}
}