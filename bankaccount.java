class bankaccount {
    //private variable data hiding
    private double balance;
    //method to deposit money
    public void deposit(double amount){
        if(amount>0){
            balance = balance + amount;
            System.out.println("Amount deposited:"+amount);
        }else{
            System.out.println("Invalide deposit amount");
        }
    }
    //method to withdraw
    public void withdraw(double amount){
        if(amount>0 && amount <=balance){
            balance = balance - amount;
            System.out.println("amount withdraw:"+amount);
        }else{
            System.out.println("Insufficient amount");
        }
    }
    public void displayBalance(){
        System.out.println("current balance:"+balance);
    }

    static void main(String[] args){
        bankaccount account = new bankaccount();
        account.deposit(5000);
        account.withdraw(2000);
        account.displayBalance();

    }
}
