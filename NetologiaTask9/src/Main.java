import deals.Deal;
import deals.Expenditure;
import deals.Sale;
import taxes.TaxSystem;
import taxes.USN_debit;
import taxes.USN_debit_minus_credit;


public class Main {

    public static void main(String[] args) {


        TaxSystem taxSystem1 = new USN_debit();
        TaxSystem taxSystem2 = new USN_debit_minus_credit();


        Company company = new Company("Pepega", taxSystem1);
        String nameThing = "Телефон";
        int price = 8456;

        Deal[] deals = {new Sale("Продажа " + nameThing + " на " + price + " руб.",
                0, 8763, nameThing, price),
                new Expenditure("Покупка " + nameThing + " на " + price + " руб.",
                        5433, 0, nameThing, price)};


        int amount = 3423;
        company.shiftMoney(amount);
        amount = -234;
        company.shiftMoney(amount);
        company.payTaxes();
        company.setTax(taxSystem2);
        amount = 35254;
        company.shiftMoney(amount);
        amount = -4234;
        company.shiftMoney(amount);
        company.payTaxes();


        company.applyDeals(deals);


    }
}