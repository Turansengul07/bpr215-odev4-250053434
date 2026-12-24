import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

public class Main {
    private static final String SARAY = "Saray";
    private static final String KADIPASA = "Kadıpaşa";
    private static final String OBA = "Oba";
    private static final String CIKCILLI = "Cikcilli";
    private static final String TOSMUR = "Tosmur";
    private static final String KESTEL = "Kestel";
    private static final String MAHMUTLAR = "Mahmutlar";
    private static final String KONAKLI = "Konaklı";
    private static final String TURKLER = "Türkler";
    private static final String AVSALLAR = "Avsallar";

    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 4 | Turan Şengül | 250053434");

        // 2. Heap deneyi: 8 talebi oluştur ve List<FaultTicket> içinde sakla
        List<FaultTicket> tickets = new ArrayList<>();
        tickets.add(new FaultTicket(KESTEL, "Trafo arızası", 1));
        tickets.add(new FaultTicket(OBA, "Sokak lambası yanmıyor", 3));
        tickets.add(new FaultTicket(AVSALLAR, "Su borusu patladı", 1));
        tickets.add(new FaultTicket(TOSMUR, "Elektrik kesintisi", 2));
        tickets.add(new FaultTicket(KONAKLI, "Sinyal direği eğildi", 2));
        tickets.add(new FaultTicket(MAHMUTLAR, "Kablo koptu", 1));
        tickets.add(new FaultTicket(CIKCILLI, "Sayaç arızası", 3));
        tickets.add(new FaultTicket(TURKLER, "Pano yangını riski", 1));

        MinHeap<FaultTicket> customHeap = new MinHeap<>();
        Queue<FaultTicket> javaQueue = new PriorityQueue<>();

        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
            javaQueue.add(ticket);
        }

        System.out.println("\n--- Heap Karşılaştırması (MinHeap vs PriorityQueue) ---");
        boolean allMatch = true;
        while (!customHeap.isEmpty() && !javaQueue.isEmpty()) {
            FaultTicket fromCustom = customHeap.removeMin();
            FaultTicket fromJava = javaQueue.poll();
            System.out.println("MinHeap: " + fromCustom + "   ||   PriorityQueue: " + fromJava);
            if (!fromCustom.equals(fromJava)) {
                allMatch = false;
            }
        }
        System.out.println("Sıralar tamamen aynı mı? " + allMatch);

        // Aynı 8 talep nesnesini simülasyon için yeniden MinHeap'e ekle
        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
        }

        // 3. Graf kurulumu
        NeighborhoodGraph graph = new NeighborhoodGraph();
        String[] neighborhoods = {
            SARAY, KADIPASA, OBA, CIKCILLI, TOSMUR,
            KESTEL, MAHMUTLAR, KONAKLI, TURKLER, AVSALLAR
        };
        for (String name : neighborhoods) {
            graph.addNeighborhood(name);
        }

        graph.addRoad(SARAY, KADIPASA);
        graph.addRoad(SARAY, OBA);
        graph.addRoad(SARAY, CIKCILLI);
        graph.addRoad(KADIPASA, KONAKLI);
        graph.addRoad(KONAKLI, TURKLER);
        graph.addRoad(TURKLER, AVSALLAR);
        graph.addRoad(OBA, CIKCILLI);
        graph.addRoad(OBA, TOSMUR);
        graph.addRoad(TOSMUR, KESTEL);
        graph.addRoad(KESTEL, MAHMUTLAR);
        graph.addRoad(CIKCILLI, KESTEL);

        System.out.println("\n--- Graf Gezinme ve En Kısa Yollar (Başlangıç) ---");
        System.out.println("BFS (Saray): " + graph.bfsOrder(SARAY));
        System.out.println("DFS (Saray): " + graph.dfsOrder(SARAY));
        System.out.println("En kısa yol (Saray -> Mahmutlar): " + graph.shortestPath(SARAY, MAHMUTLAR));
        System.out.println("En kısa yol (Saray -> Avsallar): " + graph.shortestPath(SARAY, AVSALLAR));

        // 4. ve 5. Simülasyon ve yol kapanması
        System.out.println("\n--- Saha Ekibi Simülasyonu ---");
        String currentLocation = SARAY;
        int totalRoadsTraveled = 0;
        int completedCount = 0;
        List<FaultTicket> deferredTickets = new ArrayList<>();

        while (!customHeap.isEmpty()) {
            FaultTicket ticket = customHeap.removeMin();
            List<String> route = graph.shortestPath(currentLocation, ticket.getNeighborhood());

            if (route.isEmpty()) {
                System.out.println("Talep " + ticket + " -> ulaşılamıyor, ertelendi (ekip " + currentLocation + " mahallesinde kaldı).");
                deferredTickets.add(ticket);
            } else {
                int roads = route.size() - 1;
                totalRoadsTraveled += roads;
                System.out.println("Talep " + ticket + " | Rota: " + route + " | Geçilen yol: " + roads);
                currentLocation = ticket.getNeighborhood();
                completedCount++;

                if (completedCount == 1) {
                    System.out.println("\n[DUYURU] Yollar kapandı: " + TURKLER + " - " + AVSALLAR
                            + " ve " + CIKCILLI + " - " + KESTEL);
                    graph.removeRoad(TURKLER, AVSALLAR);
                    graph.removeRoad(CIKCILLI, KESTEL);
                    System.out.println("Kapanma sonrası en kısa yol (Saray -> Mahmutlar): "
                            + graph.shortestPath(SARAY, MAHMUTLAR) + "\n");
                }
            }
        }

        // 6. Gün sonu özeti
        System.out.println("\n--- Gün Sonu Özeti ---");
        System.out.println("Toplam geçilen yol sayısı: " + totalRoadsTraveled);
        System.out.println("Ertelenen talepler (" + deferredTickets.size() + "):");
        for (FaultTicket deferred : deferredTickets) {
            System.out.println("  - " + deferred);
        }

        Map<Integer, Integer> priorityCounts = new TreeMap<>();
        for (FaultTicket ticket : tickets) {
            priorityCounts.put(ticket.getPriority(), priorityCounts.getOrDefault(ticket.getPriority(), 0) + 1);
        }
        System.out.println("Önceliklere göre talep sayıları (günün 8 talebi):");
        for (Map.Entry<Integer, Integer> entry : priorityCounts.entrySet()) {
            System.out.println("  Öncelik " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
