package airline_decorator;

public class BaseTicket implements Ticket {
    private String passengerName; // Додаємо поле для імені

    // Конструктор тепер вимагає ім'я пасажира
    public BaseTicket(String name) {
        this.passengerName = name;
    }

    @Override
    public double getPrice() {
        return 1200.0;
    }

    @Override
    public String getDescription() {
        // Додаємо ім'я в опис
        return "Пасажир: " + passengerName + " | Базовий квиток на рейс (1200 грн)";
    }
}