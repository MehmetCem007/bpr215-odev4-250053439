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
    // 1. Başlık Satırı (Kendi adınızı ve öğrenci numaranızı giriniz)
    System.out.println("BPR215 Ödev 4 | Mehmet Cem Erkan | 250053439");
    System.out.println("==========================================================================");


    System.out.println("\n--- 2. HEAP DENEYİ (MinHeap vs PriorityQueue) ---");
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
    Queue<FaultTicket> javaPriorityQueue = new PriorityQueue<>();

    for (FaultTicket ticket : tickets) {
      customHeap.insert(ticket);
      javaPriorityQueue.offer(ticket);
    }

    boolean ordersMatch = true;
    System.out.println("MinHeap Çıktısı\t\t\t\t| Java PriorityQueue Çıktısı");
    System.out.println("--------------------------------------------------------------------------");
    while (!customHeap.isEmpty() && !javaPriorityQueue.isEmpty()) {
      FaultTicket fromCustom = customHeap.removeMin();
      FaultTicket fromJava = javaPriorityQueue.poll();
      if (!fromCustom.equals(fromJava)) {
        ordersMatch = false;
      }
      System.out.printf("%-39s | %s%n", fromCustom, fromJava);
    }
    System.out.println("Sıralamalar birebir aynı mı?: " + (ordersMatch ? "Evet, aynı." : "Hayır, farklı."));


    for (FaultTicket ticket : tickets) {
      customHeap.insert(ticket);
    }


    System.out.println("\n--- 3. MAHALLE GRAFI VE GEZİNME SIRALARI ---");
    NeighborhoodGraph roadNetwork = new NeighborhoodGraph();
    roadNetwork.addNeighborhood(SARAY);
    roadNetwork.addNeighborhood(KADIPASA);
    roadNetwork.addNeighborhood(OBA);
    roadNetwork.addNeighborhood(CIKCILLI);
    roadNetwork.addNeighborhood(TOSMUR);
    roadNetwork.addNeighborhood(KESTEL);
    roadNetwork.addNeighborhood(MAHMUTLAR);
    roadNetwork.addNeighborhood(KONAKLI);
    roadNetwork.addNeighborhood(TURKLER);
    roadNetwork.addNeighborhood(AVSALLAR);

    roadNetwork.addRoad(SARAY, KADIPASA);
    roadNetwork.addRoad(SARAY, OBA);
    roadNetwork.addRoad(SARAY, CIKCILLI);
    roadNetwork.addRoad(KADIPASA, KONAKLI);
    roadNetwork.addRoad(KONAKLI, TURKLER);
    roadNetwork.addRoad(TURKLER, AVSALLAR);
    roadNetwork.addRoad(OBA, CIKCILLI);
    roadNetwork.addRoad(OBA, TOSMUR);
    roadNetwork.addRoad(TOSMUR, KESTEL);
    roadNetwork.addRoad(KESTEL, MAHMUTLAR);
    roadNetwork.addRoad(CIKCILLI, KESTEL);

    System.out.println("Saray'dan BFS Sırası         : " + roadNetwork.bfsOrder(SARAY));
    System.out.println("Saray'dan DFS Sırası         : " + roadNetwork.dfsOrder(SARAY));
    System.out.println("Saray -> Mahmutlar (Başlangıç): " + roadNetwork.shortestPath(SARAY, MAHMUTLAR));
    System.out.println("Saray -> Avsallar (Başlangıç) : " + roadNetwork.shortestPath(SARAY, AVSALLAR));


    System.out.println("\n--- 4 & 5. SAHA EKİBİ SİMÜLASYONU ---");
    String currentLocation = SARAY;
    int totalRoadsTraveled = 0;
    int completedCount = 0;
    List<FaultTicket> postponedTickets = new ArrayList<>();

    while (!customHeap.isEmpty()) {
      FaultTicket nextTicket = customHeap.removeMin();
      String targetNeighborhood = nextTicket.getNeighborhood();
      List<String> route = roadNetwork.shortestPath(currentLocation, targetNeighborhood);

      if (route.isEmpty()) {
        System.out.println("Talep: " + nextTicket + " -> Konum (" + currentLocation
                + ") üzerinden ulaşılamıyor, ertelendi.");
        postponedTickets.add(nextTicket);
      } else {
        int roadsPassed = route.size() - 1;
        totalRoadsTraveled += roadsPassed;
        System.out.println("Talep: " + nextTicket);
        System.out.println("  Rota: " + route + " | Geçilen yol: " + roadsPassed);
        currentLocation = targetNeighborhood;
        completedCount++;


        if (completedCount == 1) {
          roadNetwork.removeRoad(TURKLER, AVSALLAR);
          roadNetwork.removeRoad(CIKCILLI, KESTEL);
          System.out.println("\n[DUYURU] Yol kapanması: Türkler - Avsallar ve Cikcilli - Kestel yolları kapandı!");
          System.out.println("[DUYURU] Kapanma sonrası Saray -> Mahmutlar en kısa yol: "
                  + roadNetwork.shortestPath(SARAY, MAHMUTLAR) + "\n");
        }
      }
    }


    System.out.println("\n--- 6. GÜN SONU ÖZETİ ---");
    System.out.println("Ekibin toplam geçtiği yol sayısı: " + totalRoadsTraveled);
    System.out.println("Ertelenen talepler (" + postponedTickets.size() + " adet): " + postponedTickets);

    Map<Integer, Integer> priorityCounts = new TreeMap<>();
    for (FaultTicket ticket : tickets) {
      int p = ticket.getPriority();
      priorityCounts.put(p, priorityCounts.getOrDefault(p, 0) + 1);
    }
    System.out.println("Önceliklere göre günün tüm talepleri (1=Acil, 2=Yüksek, 3=Normal): " + priorityCounts);
  }
}
