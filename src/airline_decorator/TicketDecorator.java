package airline_decorator;

public abstract class TicketDecorator implements Ticket {
    protected Ticket decoratedTicket;

    public TicketDecorator(Ticket ticket) {
        this.decoratedTicket = ticket;
    }

    public double getPrice() {
        return decoratedTicket.getPrice();
    }

    public String getDescription() {
        return decoratedTicket.getDescription();
    }
}