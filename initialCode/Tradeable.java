public interface Tradeable {
    String getSymbol();

    double getCurrentPriceValue();

    boolean isAvailableForTrading();

    default String getTradingInfo() {
        String status = isAvailableForTrading() ? "Available" : "Unavailable";
        return String.format("Tradeable: %s at $%.1f (%s)", getSymbol(), getCurrentPriceValue(), status);
    }
}
