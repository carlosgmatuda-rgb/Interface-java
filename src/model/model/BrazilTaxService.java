package model.model;

public class BrazilTaxService implements TaxService {
    public double tax(double amount) { // double está em d minusculo porque sempre vai ter
        // um valor e smepre vai retornar
        if (amount <= 100.00) {
            return amount * 0.2;
        } else {
            return amount * 0.15;
        }
    }
}
