/**
 * Money.java
 */
public class Money {
    private long dollars;
    private long cents;

    /**
     * Default constructor 
     */
    public Money() {
        this.dollars = 0;
        this.cents = 0;
    }

    /**
     * @param dollars 
     */
    public Money(long dollars) {
        this.dollars = dollars;
        this.cents = 0;
    }

    /**
     * @param dollars 
     * @param cents 
     */
    public Money(long dollars, long cents) {
        this.dollars = dollars + cents / 100;
        this.cents = cents % 100;
    }

    /**
     * @param amount 
     */
    public Money(double amount) {
        long totalCents = Math.round(amount * 100);
        this.dollars = totalCents / 100;
        this.cents = totalCents % 100;
    }

    /**
     * @param other 
     */
    public Money(Money other) {
        if (other != null) {
            this.dollars = other.dollars;
            this.cents = other.cents;
        } else {
            this.dollars = 0;
            this.cents = 0;
        }
    }

    /**
     * @param other 
     */
    public void add(Money other) {
        if (other != null) {
            this.dollars += other.dollars;
            this.cents += other.cents;
            if (this.cents >= 100) {
                this.dollars += this.cents / 100;
                this.cents = this.cents % 100;
            }
        }
    }

    /**
     * @param other 
     */
    public void subtract(Money other) {
        if (other != null) {
            long thisTotalCents = this.dollars * 100 + this.cents;
            long otherTotalCents = other.dollars * 100 + other.cents;
            long resultCents = thisTotalCents - otherTotalCents;
            this.dollars = resultCents / 100;
            this.cents = resultCents % 100;
        }
    }

    /**
     * @param other 
     * @return 
     */
    public int compareTo(Money other) {
        if (other == null) {
            return 1;
        }
        long thisTotalCents = this.dollars * 100 + this.cents;
        long otherTotalCents = other.dollars * 100 + other.cents;
        return Long.compare(thisTotalCents, otherTotalCents);
    }

    /**
     * @param obj 
     * @return 
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Money other = (Money) obj;
        return this.dollars == other.dollars && this.cents == other.cents;
    }

    /**
     * @return 
     */
    @Override
    public String toString() {
        return String.format("$%d.%02d", dollars, Math.abs(cents));
    }

    /**
     
     * @return 
     */
    public long getDollars() {
        return dollars;
    }

    /**
     * @return 
     */
    public long getCents() {
        return cents;
    }

    /**
     * @param dollars 
     */
    public void setDollars(long dollars) {
        this.dollars = dollars;
    }

    /**
     * @param cents 
     */
    public void setCents(long cents) {
        this.dollars += cents / 100;
        this.cents = cents % 100;
    }

    /**
     * @return 
     */
    public double getAmount() {
        return dollars + cents / 100.0;
    }
}
