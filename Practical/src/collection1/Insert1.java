package collection1;

import java.util.ArrayList;

public class Insert1 {
	
	ArrayList a=new ArrayList();
	
	void insertVakue() {
	  a.add(12);
	  a.add(14);
	  a.add(12);
	  a.add(78);
	  a.add(47);
	  a.add(55);
	  
	  
	 int b= a.size(); 
	  
	  for(int i=0;i<a.size();i++) {
		  System.out.print(a.get(i)+" ,");
//		  System.out.println(a.get(i));
		  
	  }
	  
	}
	public static void main(String[] args) {
		Insert1 i1=new Insert1();
		
		i1.insertVakue();
	}

}
