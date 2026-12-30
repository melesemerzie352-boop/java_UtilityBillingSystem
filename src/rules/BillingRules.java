package rules;

public interface BillingRules {

    double PRICE_PER_UNIT = 3.0;
    double SERVICE_CHARGE = 50.0;

    double calculateBill();

    void printBill();
}