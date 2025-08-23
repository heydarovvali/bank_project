package proxy_pattern_example3;

public class ProxyBankService implements BankService {
    private BankService realBankService;
    private String authorizedUser;

    public ProxyBankService(String authorizedUser) {
        this.authorizedUser = authorizedUser;
        this.realBankService = new RealBankService();
    }

    @Override
    public void withdraw(String accountNumber, int amount) {
        if (authorizedUser.equals("Elvin123")) {
            System.out.println("✅ İcazə təsdiqləndi: " + authorizedUser);
            realBankService.withdraw(accountNumber, amount);
        }else {
            System.out.println("⛔ İcazə Rədd Edildi! Qeyri-qanuni istifadəçi: " + authorizedUser);
        }
    }
}
