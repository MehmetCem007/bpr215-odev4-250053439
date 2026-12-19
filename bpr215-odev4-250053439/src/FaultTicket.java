public class FaultTicket implements Comparable<FaultTicket> {
    private static int nextTicketNo = 1;

    private final int ticketNo;
    private final String neighborhood;
    private final String description;
    private final int priority;

    public FaultTicket(String neighborhood, String description, int priority) {
        if (priority < 1 || priority > 3) {
            throw new IllegalArgumentException("Öncelik 1 ile 3 arasında olmalıdır: " + priority);
        }
        if (neighborhood == null || neighborhood.trim().isEmpty()) {
            throw new IllegalArgumentException("Mahalle adı boş olamaz.");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Açıklama boş olamaz.");
        }
        this.ticketNo = nextTicketNo++;
        this.neighborhood = neighborhood;
        this.description = description;
        this.priority = priority;
    }

    public int getTicketNo() {
        return ticketNo;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(FaultTicket other) {
        int priorityComparison = Integer.compare(this.priority, other.priority);
        if (priorityComparison != 0) {
            return priorityComparison;
        }
        return Integer.compare(this.ticketNo, other.ticketNo);
    }

    @Override
    public String toString() {
        String label;
        if (priority == 1) {
            label = "[ACIL]";
        } else if (priority == 2) {
            label = "[YUKSEK]";
        } else {
            label = "[NORMAL]";
        }
        return "#" + ticketNo + " " + label + " " + neighborhood + " " + description;
    }
}
