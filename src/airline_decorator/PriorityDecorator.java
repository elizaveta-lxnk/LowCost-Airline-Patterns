package airline_decorator;

public class PriorityDecorator extends TicketDecorator {
    public PriorityDecorator(Ticket ticket) {
        super(ticket);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 400.0; // Додаємо вартість пріоритету
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + пріоритетна посадка (400 грн)";
    }
}