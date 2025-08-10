package ExceptionHandling;
	// For Checked(CompileTime Exception) extends the class Exception 
	// For Checked exception throws must be placed in the method signature
	// For Unchecked (Runtime Exception) extends the class RuntimeException 
	// For Unchecked exception throws is an optional
	class InsufficientBalanceException extends RuntimeException{
		InsufficientBalanceException(String message){
			super(message);
		}
	}
	class CustomException{
		private int balance=20000;
		void withdraw(int amount)  {
			if(amount>balance) {
				throw new InsufficientBalanceException("Insufficient Balance. Available Balance is "+balance);
			}
			balance-=amount;
			System.out.println("Withdrawal successful. Remaining balance is "+ balance);
		}
	}          
	public class ATM {
		public static void main(String[] args) {
			CustomException atm = new CustomException();  // Create an instance of CustomException
		try {
				atm.withdraw(16000);
			}
			catch(InsufficientBalanceException e) {
				System.out.println(e.getMessage());
			}
		}
	}