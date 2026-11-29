package bank;

public class Bankomats {

    public void deposit(NorekinuKarte card, double amount) {
        card.depositMoney(amount);
    }

    public boolean withdraw(NorekinuKarte card, double amount) {
        return card.withdrawMoney(amount);
    }

}
