import java.util.Scanner;
class aadhar_user

  
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		System.out.println("\t\t welcome to aadhar portal ");
		System.out.println("\t\t please fill the below form to open aadhar portal" );
		System.out.println("Name:" );
		String name=sc.next();
		System.out.println("dob:" );
		int dob=sc.nextInt();
		System.out.println("gender:" );
		String gender=sc.next();
		System.out.println("phone number:" );
		long phoneno=sc.nextLong();
		System.out.println("address:" );
		String address=sc.next();
		 aadhar aadhar=new aadhar(name,dob,gender,address,phoneno);
		  int choice;
		  do{
			System.out.println("1.get deatils\n 2.set Details\n 0.Exit:" );
			System.out.println("enter your choice :" );
			choice =sc.nextInt();
			if(choice ==1)
			  {
				int choice2;
				do{
					System.out.println("1.Name\n 2.dob\n 3.gender\n 4.address\n 5.phoneno\n 6.aadharno\n 7.exit" );
					System.out.println("enter your choice" );
					choice2=sc.nextInt();
					switch(choice2){
						case 1:
							System.out.println("name " + aadhar.getName());
						
						break;
						case 2:
							System.out.println("dob:" + aadhar.getDob() );
						
						break;
						case 3:
							System.out.println("gender:" +aadhar.getGender() );
							
						
						break;
						case 4:
							System.out.println("address:" +aadhar.getAddress() );
						
						break;
						case 5:
							
							System.out.println("phoneno:" + aadhar.getPhoneno() );
							
						
						break;
						case 6:
							System.out.println("aadharno:" +aadhar.getAadharno() );
					case 7:
					break;
					default:
						
						System.out.println("enter  the invalid  choice" );
						
				}
			  } while(choice2!=7);
			  }
		  }
		  
		   
		  
		  while(choice!=0);
		 
				

		
	}
}
