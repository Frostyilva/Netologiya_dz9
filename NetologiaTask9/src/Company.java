import deals.Deal;
import taxes.TaxSystem;


public class Company {
    protected String title;
    protected int debit = 0;
    protected int credit = 0;


    TaxSystem taxSystem;


    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public int shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
            return debit;
        }
        if (amount < 0) {
            credit += Math.abs(amount);
            return credit;
        } else {
            return 0;
        }
    }


    public void setTax(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;

    }

    public void payTaxes() {
        System.out.println("Компания " + title + " уплатила налог в размере: " + taxSystem.calcTaxFor(debit, credit) + " руб.");
        debit = 0;
        credit = 0;
    }

    public int applyDeals(Deal[] deals) {

        for (Deal deal : deals) {
            debit += deal.getDebit();
            credit += deal.getCredit();
            deal.getComment();
        }
        int difference = debit - credit;
        System.out.println("Разница между дебетом и кредитами составляет: " + difference);


        payTaxes();
        return difference;
    }


}


