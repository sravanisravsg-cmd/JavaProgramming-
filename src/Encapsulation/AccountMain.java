package Encapsulation;

public class AccountMain {

	public static void main(String[] args) {
    Account act=new Account();
     act.setAccno(1000);
     act.setName("Sravani");
     act.setAmount(200.23);
     
     System.out.println(act.getAccno());
     System.out.println(act.getAmount());
     System.out.println(act.getName());
	}

}
