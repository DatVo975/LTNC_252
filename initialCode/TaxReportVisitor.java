public class TaxReportVisitor implements InstrumentVisitor {
    private double totalTaxLiability = 0.0;
    private final StringBuilder reportBuilder = new StringBuilder();

    @Override
    public void visit(Stock stock) {
        double tax = stock.getCurrentPriceValue() * 0.15;
        totalTaxLiability += tax;
        reportBuilder.append(String.format("Stock %s: Tax = $%.2f\n", stock.getSymbol(), tax));
    }

    @Override
    public void visit(Bond bond) {
        double tax = bond.annualCouponPayment(1) * 0.30;
        totalTaxLiability += tax;
        reportBuilder.append(String.format("Bond %s: Tax = $%.2f\n", bond.getSymbol(), tax));
    }

    @Override
    public void visit(Option option) {
        double tax = option.getCurrentPriceValue() * 0.20;
        totalTaxLiability += tax;
        reportBuilder.append(String.format("Option %s: Tax = $%.2f\n", option.getSymbol(), tax));
    }

    @Override
    public void visit(Future future) {
        double tax = future.getCurrentPriceValue() * 0.20;
        totalTaxLiability += tax;
        reportBuilder.append(String.format("Future %s: Tax = $%.2f\n", future.getSymbol(), tax));
    }

    public double getTotalTaxLiability() {
        return totalTaxLiability;
    }

    public String getReport() {
        return reportBuilder.toString() + String.format("--- Total Tax Liability: $%.2f ---", totalTaxLiability);
    }
}