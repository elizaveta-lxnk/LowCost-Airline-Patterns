package airline_decorator;

public class TimedPricingDecorator extends TicketDecorator {
    private int daysUntilFlight;

    public TimedPricingDecorator(Ticket ticket, int daysUntilFlight) {
        super(ticket);
        this.daysUntilFlight = daysUntilFlight;
    }

    @Override
    public double getPrice() {
        double currentPrice = super.getPrice();
        // Якщо до рейсу менше 7 днів, ціна зростає на 50%
        if (daysUntilFlight < 7) {
            return currentPrice * 1.5;
        }
        return currentPrice;
    }

    @Override
    public String getDescription() {
        String urgency = (daysUntilFlight < 7) ? " (Термінове бронювання! + 50%)" : "";
        return super.getDescription() + urgency;
    }
}