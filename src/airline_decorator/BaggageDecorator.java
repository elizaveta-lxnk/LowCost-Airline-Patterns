package airline_decorator;

public class BaggageDecorator extends TicketDecorator {
    public BaggageDecorator(Ticket ticket) {
        super(ticket);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 1500.0; // Додаємо вартість багажу
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + провіз багажу (1500 грн)";
    }
}