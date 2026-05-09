package deals;

public class Sale extends Deal {

    String nameThing;
    int price;
    public Sale (String comment, int creditChange, int debitChange, String nameThing, int price) {
        super(comment, creditChange, debitChange);

        this.creditChange = creditChange;
        this.debitChange = debitChange;
        this.nameThing = nameThing;
        this.price = price;
        this.comment = comment;
    }

    @Override
    public int getDebit() {
        debitChange = price;
        return debitChange;
    }

    @Override
    public int getCredit() {
        creditChange = 0;
        return creditChange;
    }

}
