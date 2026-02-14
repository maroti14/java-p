package examQuetion;

public class Employee extends Goverment {
	String name;
	double gross_sal;
	String Com_d;
	double total_income;
	double totalTax;
	public Employee(String name, double gross_sal, String com_d, double total_income, double totalTax) {
		super();
		this.name = name;
		this.gross_sal = gross_sal;
		Com_d = com_d;
		this.total_income = total_income;
		this.totalTax = totalTax;
	}
	
	double taxPay() {
		double total_income=gross_sal*12;
		double totalTax = 0;
		
		if(total_income<250000) {
			System.out.println("no tax");
		}
		else if(total_income <500000 && total_income>=250001) {
			totalTax=total_income*5/100;
		}
		else if(total_income<1000000&&total_income>=500001) {
			totalTax=total_income*12/100;
		}
		else if(total_income>=1000000) {
			totalTax=total_income*30/100;
			
		}
		return totalTax;
		
		
	}
	
	void show(Employee e) {
	   System.out.println("total income-->"+total_income);
	   System.out.println("totaltax-->"+totalTax);
		
	}
	

}
