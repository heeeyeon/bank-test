public class AccountTest {

	public static void main(String[] args) {
        AccountTest test = new AccountTest();

		Customer c1 = new Customer("홍길동","11-11","서울시 강남구");
        Account a1 = new Account("11-11-11", c1, 500);
        System.out.println("계좌 생성");
        System.out.println(a1.getAccountInfo());

        Customer c2 = new Customer("김철수","11-12","경기도 고양시");
        Account a2 = new Account("11-11-12", c2, 1000);
        System.out.println("계좌 생성");
        System.out.println(a2.getAccountInfo());

		test.deposit(a1, 1250);
        System.out.println();
        test.transfer(a1, a2, 300);
	}

	public void deposit(Account a, long amount){
		a.deposit(amount);
		System.out.println("====================입금==========================");
		System.out.printf("%s고객 %s 계좌에 ￦%,d원이 입금 되었습니다.\n", a.getCustomer().getName(), a.getAccNo(), amount);
		System.out.printf("현재 잔고는 : ￦%,d원 입니다.\n", a.getBalance());
		System.out.println("==================================================");
	}

    public void transfer(Account source, Account target, long amount){
        source.transfer(amount, target);
        System.out.println("====================이체==========================");
        System.out.printf("%s고객 %s 계좌에 ￦%,d원이 %s고객 %s 계좌로 이체 되었습니다.\n", source.getCustomer().getName(), source.getAccNo(), amount, target.getCustomer().getName(), target.getAccNo());
        System.out.printf("현재 잔고는 : ￦%,d원 입니다.\n", source.getBalance());
        System.out.println("==================================================");
    }

}









