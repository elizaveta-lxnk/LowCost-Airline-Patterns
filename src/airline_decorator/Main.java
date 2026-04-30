package airline_decorator;

public class Main {
    public static void main(String[] args) {

        // --- КЛІЄНТ 1: Раннє бронювання ---
        Ticket earlyTicket = new BaseTicket("Вікторія Колос");
        // 1. Ціна за час (націнки немає, бо 30 днів)
        earlyTicket = new TimedPricingDecorator(earlyTicket, 30);
        // 2. Додаємо багаж
        earlyTicket = new BaggageDecorator(earlyTicket);

        System.out.println("--- Раннє бронювання ---");
        System.out.println(earlyTicket.getDescription());
        System.out.println("Ціна: " + earlyTicket.getPrice() + " грн");


        // --- КЛІЄНТ 2: Бронювання в останній момент (без пріоритету) ---
        Ticket lastMinuteTicket = new BaseTicket("Олексій Липка");
        // 1. СПОЧАТКУ націнка на квиток (1200 * 1.5 = 1800)
        lastMinuteTicket = new TimedPricingDecorator(lastMinuteTicket, 3);
        // 2. ПОТІМ багаж (+1500). Разом: 3300
        lastMinuteTicket = new BaggageDecorator(lastMinuteTicket);

        System.out.println("\n--- Бронювання в останній момент ---");
        System.out.println(lastMinuteTicket.getDescription());
        System.out.println("Ціна: " + lastMinuteTicket.getPrice() + " грн");


        // --- КЛІЄНТ 3: Терміново + Пріоритет + Багаж ---
        Ticket VIPClient = new BaseTicket("Іван Іващенко");
        // 1. Націнка лише на квиток (1200 * 1.5 = 1800)
        VIPClient = new TimedPricingDecorator(VIPClient, 2);
        // 2. Додаємо багаж (1800 + 1500 = 3300)
        VIPClient = new BaggageDecorator(VIPClient);
        // 3. Додаємо пріоритетність (3300 + 400 = 3700)
        VIPClient = new PriorityDecorator(VIPClient);

        System.out.println("\n--- Термінове бронювання з пріоритетом ---");
        System.out.println(VIPClient.getDescription());
        System.out.println("Ціна: " + VIPClient.getPrice() + " грн");
    }
}