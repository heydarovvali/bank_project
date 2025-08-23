package proxy_pattern_example3;

public class RealBankService implements BankService {

    @Override
    public void withdraw(String accountNumber, int amount) {
        System.out.println("💵 " + amount + " AZN account " + accountNumber + " nömrəli hesaba çıxarıldı.");

    }
}
