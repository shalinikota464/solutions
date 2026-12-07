
abstract class Insurance {

    protected String policyHolder;
    protected double insuredAmount;

    Insurance(String policyHolder, double insuredAmount) {
        this.policyHolder = policyHolder;
        this.insuredAmount = insuredAmount;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("Policy Holder: " + policyHolder);
        System.out.println("Insured Amount: " + insuredAmount);
        System.out.println("Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    CarInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return insuredAmount * 0.05;
    }
}

class BikeInsurance extends Insurance {

    BikeInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return insuredAmount * 0.03;
    }
}

class HealthInsurance extends Insurance {

    HealthInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return insuredAmount * 0.08;
    }
}

public class InsuranceDemo {

    public static void main(String[] args) {

        Insurance i1 = new CarInsurance("Shalini", 500000);

        Insurance i2 = new BikeInsurance("Ravi", 100000);

        Insurance i3 = new HealthInsurance("Kumar", 300000);

        System.out.println("Car Insurance");
        i1.displayReport();

        System.out.println("\nBike Insurance");
        i2.displayReport();

        System.out.println("\nHealth Insurance");
        i3.displayReport();
    }
}