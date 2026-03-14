import java.util.*;
class aadhar

  
{
	static Scanner sc=new Scanner(System.in);
	private  String name;
	private int dob;
	private  String gender;
	private  String address;
	private  long phoneno;
	private static long aadharno;
	
	aadhar(String name,int dob,String gender,String address,long phoneno){
		this.name=name;
		this.dob=dob;
		this.gender=gender;
		this.address=address;
		this.phoneno=phoneno;
		generateAadharno();
		System.out.println("aadhar portal open successfully" );
		
	}
	{
		aadharno=324222313;
	}
	public void generateAadharno(){
		Random r=new Random();
		aadharno=r.nextInt(1000,99999);
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name){
		if(verification()){
			this.name=name;
			System.out.println("name update successfully " );
			
		}
		else{
			System.out.println("verification failure:" );
		}
	}
	public int getDob(){
		return dob;
	}
	public String getGender(){
		return gender;
	}
	public String getAddress(){
		return address;
	}
	public void setAddress(){
		if(verification()){
			this.address=address;
			System.out.println("address is change successfully" );
			
		}
		else{
			System.out.println("address not change:" );
		}
	}
		public long getPhoneno(){
			return phoneno;
		}
		public void setPhoneno(){
			if(verification()){
				this.phoneno=phoneno;
				System.out.println("phoneno change successfully" );
				
			}
			else{
				System.out.println("phoneno failure" );
				
			}
		}
			public long getAadharno(){
				return aadharno;
			
		}
	
	public boolean verification(){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter your registered mobile number:" );
		long m=sc.nextLong();
		if(phoneno==m){
			int otp=new Random().nextInt(1000,9999);
			System.out.println("otp: " +otp );
			System.out.println("enter the otp displayed" );
			int user_otp=sc.nextInt();
			if(otp==user_otp)
			{
				return true;
			}
			
		}
		return false;
		
	}
	
	
}
