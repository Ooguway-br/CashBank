package Abstration.CashBank;

public class SpecialCheck {

    private double balance;

    private final double SpecialCheckLimit;

    private double UsedSpecialCheck;

    public SpecialCheck(double InitialPay){

        this.balance = InitialPay;

        this.UsedSpecialCheck = 0;

        if (InitialPay <= 500){

            this.SpecialCheckLimit = 50;

        } else {

            this.SpecialCheckLimit = InitialPay * 0.5;

        }
    }

    public double CheckYourBalance(){
        return balance;
    }

    public double CheckSpecialBankCheck(){
        return SpecialCheckLimit - UsedSpecialCheck;
    }

    public void deposit(double value){
        if (value <= 0){
            System.out.println("Invalid value for the deposit.");
            return;
        }

        if (UsedSpecialCheck > 0) {
            double rate = SpecialCheckLimit * 0.2;
            System.out.println("20% fee charged on Special Check: US$ " + rate);

            value -= rate;

            UsedSpecialCheck = 0;

        }

        balance += value;
        System.out.println("Deposit successfully completed.");

    }

    public void WithDraw(double value) {
        if (value <= 0){

            System.out.println("Invalid value for withdraw.");
            return;
        }

        double TotalBalanceAvailable = balance + CheckSpecialBankCheck();

        if (value > TotalBalanceAvailable) {

            System.out.println("Insufficient balance.");
            return;
        }

        if (value <= balance) {

            balance -= value;
        } else  {

            double remaining = value - balance;
            balance = 0;
            UsedSpecialCheck += remaining;
        }

        System.out.println("Withdraw successfully completed.");

    }

    public void PayBill(double value) {

        System.out.println("Paying the bill in the amount of US$: " + value);
        WithDraw(value);

    }

    public boolean thisUsedSpecialCheck() {
        return UsedSpecialCheck > 0;
    }

}
