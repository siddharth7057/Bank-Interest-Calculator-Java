/*2. Question:
 Create a class BankAccount with a method calculateInterest(). Create subclasses SavingsAccount (interest rate 5%) and CurrentAccount (interest rate 3%).
 Calculate interest for different account types and display it.
Explanation:
 This tests inheritance with customized implementations in child classes.
*/


public class BankInterestCalculationApp
{
	public static void main(String x[])
	{
		SavingsAccount sa = new SavingsAccount(15000);
		System.out.println("Savings Account : Interest : "+sa.calculateInterest());

		CurrentAccount ca = new CurrentAccount(10000);
		System.out.println("Current Account : Interest : "+ca.calculateInterest());
	}
}

class BankAccount
{
	double savings;
	
	BankAccount(double savings)
	{
		this.savings = savings;
	}

	double calculateInterest()
	{
		return 0.0;
	}
}

class SavingsAccount extends BankAccount
{
	SavingsAccount(double savings)
	{
		super(savings);
	}
	double calculateInterest()
	{
		return savings * (5.0/100.0);
	}
}

class CurrentAccount extends BankAccount
{
	CurrentAccount(double savings)
	{
		super(savings);
	}
	double calculateInterest()
	{
		return savings * (3.0/100.0);
	}
}
