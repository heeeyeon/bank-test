public class Customer {
	private String name; //이름
	private String ssn; //주민등록번호
	private String address; //주소

	public Customer(String name, String ssn, String address) {
		this.address = address;
		this.name = name;
		this.ssn = ssn;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getSsn() {
		return ssn;
	}
	
		
}
