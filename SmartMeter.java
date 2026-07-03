public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = true;
    }

    public double loadToken(double amount) {
        if (amount > 0) {
            creditBalance += amount;
            if (!valveOpen) valveOpen = true;
        }
        return creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (!valveOpen || creditBalance <= 0) return false;
        double cost = litres * 50;
        creditBalance -= cost;
        if (creditBalance <= 0) {
            creditBalance = 0;
            valveOpen = false;
        }
        return true;
    }

    public boolean isValveOpen() { return valveOpen; }
    public double getCreditBalance() { return creditBalance; }
    public String getMeterId() { return meterId; }
}
