/**
 * CreditCard.java
 */
public class CreditCard {
    private Person owner;
    private Money balance;
    private Money creditLimit;

    /**
     * Constructor for CreditCard
     * @param owner 
     * @param creditLimit 
     */
    public CreditCard(Person owner, Money creditLimit) {
        this.owner = owner;
        this.creditLimit = new Money(creditLimit);
        this.balance = new Money(0);
    }

    /**
     * @return 
     */
    public Money getBalance() {
        return new Money(balance);
    }

    /**
     * @return 
     */
    public Money getCreditLimit() {
        return new Money(creditLimit);
    }

    /**
     * Gets the owner's information as a string
     * @return 
     */
    public String getPersonals() {
        return owner.toString();
    }

    /**
     * Charges an amount to the credit card
     * @param amount 
     */
    public void charge(Money amount) {
        Money newBalance = new Money(balance);
        newBalance.add(amount);
        
        if (newBalance.compareTo(creditLimit) <= 0) {
            balance.add(amount);
            System.out.println("Charge: " + amount);
        } else {
            System.out.println("Exceeds credit limit");
        }
    }

    /**
     * Makes a payment on the credit card
     * @param amount 
     */
    public void payment(Money amount) {
        balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }

    /**
     * Gets available credit
     * @return 
     */
    public Money getAvailableCredit() {
        Money available = new Money(creditLimit);
        available.subtract(balance);
        return available;
    }
}
