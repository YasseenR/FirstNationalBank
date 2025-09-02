class SavingsAccount(_accountNumber: String, _name: String, _balance: Double): BankAccount(_accountNumber, _name, _balance), Depositable {

    override fun withdraw(amount: Double) {
        if (amount <= getBalance()) super.withdraw(amount)
    }

    override fun deposit(amount: Double) {

    }
}