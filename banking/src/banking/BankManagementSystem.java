package banking;

import java.util.ArrayList;
import java.util.List;

public class BankManagementSystem {
	public static void main(String[] args) {
		List<Savings> obj = new ArrayList<>();
		obj.add(new Savings("mythri","abc123",100000,"Current"));
		obj.add(new Savings("tejas","def456",200000,"Savings"));
		
		for(Savings s:obj) {
			System.out.println(s);
		}
		
		 obj.get(0).deposit(30000);     
		 obj.get(1).deposit(100000); 
		 
	     try {
			 obj.get(0).withdraw(10000);  
			 obj.get(1).withdraw(800000);
	     }catch(InsufficientBalanceException e) {
	    	 
	    	 System.out.println(e.getMessage());
	     }
	     for(Savings s:obj) {
				System.out.println(s);
			}
//
//	     obj.get(1).deposit(10000);
//	     obj.get(1).withdraw(50000);
	}

}
