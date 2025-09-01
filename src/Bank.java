public class Bank {

    private int balance = 10000;
    public void withdrawl(int amount) {
        if(amount > balance) {
            throw new insufficientbalancedexception("cannot withdraw amount greater than balance");
        }
        else {
            balance = balance - amount;
            System.out.println("withdrawn" + balance);
        }
    }
}
