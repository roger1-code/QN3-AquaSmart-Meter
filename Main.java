public class Main {
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("MTR001", 500);

        System.out.println("Meter ID: " + meter.getMeterId());
        System.out.println("Opening balance: UGX " + meter.getCreditBalance());
        System.out.println("Valve open: " + meter.isValveOpen());

        System.out.println();

        boolean firstUse = meter.recordConsumption(5);
        System.out.println("Water dispensed for 5 litres: " + firstUse);
        System.out.println("Balance after 5 litres: UGX " + meter.getCreditBalance());
        System.out.println("Valve open: " + meter.isValveOpen());

        System.out.println();

        boolean secondUse = meter.recordConsumption(20);
        System.out.println("Water dispensed for 20 litres: " + secondUse);
        System.out.println("Balance after 20 litres: UGX " + meter.getCreditBalance());
        System.out.println("Valve open: " + meter.isValveOpen());

        System.out.println();

        double newBalance = meter.loadToken(1000);
        System.out.println("Token loaded. New balance: UGX " + newBalance);
        System.out.println("Valve open after token: " + meter.isValveOpen());
    }
}
