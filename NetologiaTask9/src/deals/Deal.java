package deals;
public class Deal {

    protected String comment;
    protected int creditChange;
    protected int debitChange;

    public Deal(String comment, int creditChange, int debitChange) {
        this.comment = comment;
        this.creditChange = creditChange;
        this.debitChange = debitChange;
    }

    public int getCredit() {
        return creditChange;
    }


    public int getDebit() {
        return debitChange;
    }


    public void getComment(){
        System.out.println(comment);
    }

}
