
import java.util.*;

class TicketQueue {
    private Deque<String> tickets = new ArrayDeque<>();

    public void addTicket(String ticket) {
        tickets.addLast(ticket); // Regular ticket
    }

    public void addUrgentTicket(String ticket) {
        tickets.addFirst(ticket); // Urgent ticket
    }

    public void processNext() {
        if (!tickets.isEmpty()) {
            System.out.println("Processing: " + tickets.removeFirst());
        } else {
            System.out.println("No tickets to process!");
        }
    }
}

public class q2 {
    public static void main(String[] args) {
        TicketQueue queue = new TicketQueue();
        queue.addTicket("Ticket1");
        queue.addTicket("Ticket2");
        queue.addUrgentTicket("UrgentTicket1");
        queue.processNext();
        queue.processNext();
    }
}
