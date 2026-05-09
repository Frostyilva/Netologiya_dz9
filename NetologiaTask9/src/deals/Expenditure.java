package deals;

public class Expenditure extends Deal {

    String nameThing;
    int price;

    public Expenditure (String comment, int creditChange, int debitChange, String nameThing, int price) {
        super(comment, creditChange, debitChange);
        this.comment = comment;
        this.creditChange = creditChange;
        this.debitChange = debitChange;
        this.nameThing = nameThing;
        this.price = price;
    }

    @Override
    public int getDebit() {
        debitChange = 0;
        return debitChange;
    }

    @Override
    public int getCredit() {
        creditChange = price;
        return creditChange;
    }
}