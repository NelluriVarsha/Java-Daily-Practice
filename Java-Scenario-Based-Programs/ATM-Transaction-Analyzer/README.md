# ATM Transaction Analyzer

A Java-based ATM simulation program that processes multiple banking transactions, including deposits and withdrawals.

## Features
- Deposit and withdraw money.
- Validate transaction amounts.
- Check sufficient account balance.
- Handle invalid transactions.
- Track successful transactions.
- Display the final account balance.

## Concepts Used
- Java
- Scanner Class
- Loops
- Conditional Statements
- String Handling
- Arithmetic Operators

## How to Run

1. Clone the repository.
2. Compile the Java file:
   ```bash
   javac AtmTransactionAnalyzer.java
   ```
3. Run the program:
   ```bash
   java AtmTransactionAnalyzer
   ```

## Sample Input
```text
10000
5
DEPOSIT 2000
WITHDRAW 3000
WITHDRAW 5000
WITHDRAW 6000
DEPOSIT 1500
```

## Sample Output
```text
Deposit Successful
Withdrawal Successful
Withdrawal Successful
Insufficient Balance
Deposit Successful
Final Balance: 5500
Successful Transactions: 4
```

## Author
**Nelluri Varsha**

[GitHub](https://github.com/NelluriVarsha)
