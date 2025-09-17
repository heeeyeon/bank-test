public class Account {
	private String accNo; //계좌번호
	private Customer customer; //계좌 소유주 정보 
	private long balance; //잔고
	
	public Account(String accNo, Customer customer, long balance){
		this.accNo = accNo;
		this.customer = customer;
		this.balance = balance;
	}
	
	public Account(String accNo, Customer customer){
		this(accNo, customer, 0);
	}
	
	/**
	 *잔고조회
	 * */
	public long getBalance(){
		return balance;
	}
	
	/**ㄴ
	 * 입금
	 * */
	public void deposit(long amount){
		balance += amount;
	}
	
	/**
	 * 출금
	 * */
	public void withdraw(long amount) {
		if(balance >= amount) {
			balance -= amount;
		} else {
			System.out.println("출금 잔고가 부족합니다.");
		}//else
	}
	
	/**
	 * 이체
	 * */
	public void transfer(long amount, Account target) {
		if(amount > balance){
            System.out.println("이체 잔고가 부족합니다.");
		} else {
			balance -= amount;
			target.deposit(amount);
		}//else
	}
	
	public String getAccNo(){
		return accNo;
	}
	
	public Customer getCustomer(){
		return customer;
	}

    public String getAccountInfo() {
        return String.format("소유주:%s, 계좌번호:%s, 잔고:￦%d원", customer.getName(), accNo, balance); // ￦: ㄹ+한자
    }
	
}







