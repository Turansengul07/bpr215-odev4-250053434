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
        if (neighborhood == null || neighborhood.isBlank()) {
            throw new IllegalArgumentException("Mahalle adı boş olamaz.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Açıklama boş olamaz.");
        }

        this.ticketNo = nextTicketNo++;
        this.neighborhood = neighborhood.trim();
        this.description = description.trim();
        this.priority = priority;
    }

    public int getTicketNo() {
        return this.ticketNo;
    }

    public String getNeighborhood() {
        return this.neighborhood;
    }

    public String getDescription() {
        return this.description;
    }

    public int getPriority() {
        return this.priority;
    }

    @Override
    public int compareTo(FaultTicket other) {
        int priorityCompare = Integer.compare(this.priority, other.priority);
        if (priorityCompare != 0) {
            return priorityCompare;
        }
        return Integer.compare(this.ticketNo, other.ticketNo);
    }

    private String priorityLabel() {
        return switch (this.priority) {
            case 1 -> "[ACIL]";
            case 2 -> "[YUKSEK]";
            default -> "[NORMAL]";
        };
    }

    @Override
    public String toString() {
        return "#" + this.ticketNo + " " + priorityLabel() + " " + this.neighborhood + " " + this.description;
    }
}
