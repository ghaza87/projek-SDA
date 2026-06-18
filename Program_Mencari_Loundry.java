// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;
class GraphMatrixDijkstra {
    private int[][] matrix;
    private int numNodes;
    private static final int INF = Integer.MAX_VALUE;

    public GraphMatrixDijkstra(int numNodes) {
        this.numNodes = numNodes;
        matrix = new int[numNodes][numNodes];
        for (int i = 0; i < numNodes; i++)
            for (int j = 0; j < numNodes; j++)
                matrix[i][j] = (i == j) ? 0 : INF;
    }

    public void addEdge(int u, int v, int weight) {
        matrix[u][v] = weight;
        matrix[v][u] = weight;
    }

    public int[] dijkstra(int start) {
        int[] cost = new int[numNodes];
        boolean[] inVS = new boolean[numNodes];  

        
        for (int i = 0; i < numNodes; i++)
            cost[i] = matrix[start][i];
        cost[start] = 0;
        inVS[start] = true;

        
        for (int step = 1; step < numNodes; step++) {
            // cari cost[vi] terkecil yang belum masuk VS
            int minCost = INF, minNode = -1;
            for (int i = 0; i < numNodes; i++) {
                if (!inVS[i] && cost[i] < minCost) {
                    minCost = cost[i];
                    minNode = i;
                }
            }

            if (minNode == -1) break;
            inVS[minNode] = true; 

            
            for (int j = 0; j < numNodes; j++) {
                if (!inVS[j] && matrix[minNode][j] != INF) {
                    if (cost[j] > cost[minNode] + matrix[minNode][j])
                        cost[j] = cost[minNode] + matrix[minNode][j];
                }
            }
            
        }
        
        
        return cost;
    }

    
}



class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        GraphMatrixDijkstra g = new GraphMatrixDijkstra(5);
        g.addEdge(0, 1, 500); // V1-V2
        g.addEdge(0, 2, 450); // V2-V3
        g.addEdge(0, 3, 800); // V2-V4
        g.addEdge(4, 1, 600); // V3-V4
        g.addEdge(4, 2, 400); // V3-V5
        g.addEdge(4, 3, 300); // V4-V5
        int [] jarak = null;

            
        ArrayList<String> namLaundry = new ArrayList<>(List.of("Loundry Merahputih", "Loundry Banana", "Loundry Macha"));
        ArrayList<Integer> minHarga = new ArrayList<>(List.of(6000, 7000, 5000));
        ArrayList<Integer> maxWaktu = new ArrayList<>(List.of(42, 36, 50));
        ArrayList<Integer> minWaktu = new ArrayList<>(List.of(6, 4, 5));
        ArrayList<Integer> maxHarga = new ArrayList<>(List.of(15000, 20000, 18000));
        ArrayList<Integer> jaraklaundry = new ArrayList<>();


        System.out.println("Masukan Nama Kost Anda");
            
        while(true){
            String node = input.nextLine().toLowerCase();
            if(node.equals("kost dede")){
                jarak = g.dijkstra(0);
                break;
            }else if(node.equals("kost adi")){
               jarak = g.dijkstra(4);
                break;
            }else{
                System.out.println("nama kost yang anda masukan tidak terdaftar");
            }
        
        }
        
        for(int i = 0; i < namLaundry.size(); i++){
            jaraklaundry.add(jarak[i + 1]);
            System.out.println("Jarak " + namLaundry.get(i) + " : " + jarak[i + 1]);
        }
        
        System.out.println("Sedang Mencari Tempat Laundry Murah atau Cepat?");
        
        while(true){
            String laundrykotak = input.nextLine().toLowerCase();
            if(laundrykotak.equals("murah")){
                // Harga Minimum, Waktu, dan Jarak
                ArrayList<Float> fungsi1 = new ArrayList<>();
                ArrayList<Float> fungsi2 = new ArrayList<>();
                ArrayList<Float> fungsi3 = new ArrayList<>();
                ArrayList<Float> normalitas1 = new ArrayList<>();
                ArrayList<Float> normalitas2 = new ArrayList<>();
                ArrayList<Float> normalitas3 = new ArrayList<>();
                ArrayList<Float> bobotHarga = new ArrayList<>();
                ArrayList<Float> bobotWaktu = new ArrayList<>();
                ArrayList<Float> bobotJarak = new ArrayList<>();
                
                for(Integer n : minHarga){
                    float kuadrat1 = n * n;
                    fungsi1.add(kuadrat1);
                }
                for(Integer n : minWaktu){
                    float kuadrat = n * n;
                    fungsi2.add(kuadrat);
                }
                for(Integer n : jaraklaundry){
                    float kuadrat3 = n * n;
                    fungsi3.add(kuadrat3);
                }
                float total1 = 0;
                float total2 = 0;
                float total3 = 0;
                
                for(float x : fungsi1){
                    total1 += x;
                }
                
                for(float x : fungsi2){
                    total2 += x;
                }
                
                for(float x : fungsi3){
                    total3 += x;
                }
                
                float akar1 = (float) Math.sqrt(total1);
                float akar2 = (float) Math.sqrt(total2);
                float akar3 = (float) Math.sqrt(total3);
                
                for(Integer n : minHarga){
                    float bagi = n / akar1;
                    normalitas1.add(bagi);
                }
                
                for(Integer n : minWaktu){
                    float bagi = n / akar2;
                    normalitas2.add(bagi);
                }
                
                for(Integer n : jaraklaundry){
                    float bagi = n / akar3;
                    normalitas3.add(bagi);
                }
                    
                for(Float n : normalitas1){
                    float bagi = n * 0.55f;
                    bobotHarga.add(bagi);
                }
                for(Float n : normalitas2){
                    float bagi = n * 0.25f;
                    bobotWaktu.add(bagi);
                }
                for(Float n : normalitas3){
                    float bagi = n * 0.20f;
                    bobotJarak.add(bagi);
                }
                
                // Mengambil Nilai terkecil
                ArrayList<Float> idealpositif1 = new ArrayList<>();
                ArrayList<Float> idealpositif2 = new ArrayList<>();
                ArrayList<Float> idealpositif3 = new ArrayList<>();
                for(Float n : bobotHarga){
                    idealpositif1.add(n);
                }
                for(Float n : bobotWaktu){
                    idealpositif2.add(n);
                }
                for(Float n : bobotJarak){
                    idealpositif3.add(n);
                }
                Collections.sort(idealpositif1);
                Collections.sort(idealpositif2);
                Collections.sort(idealpositif3);
                float sortpositif1 = idealpositif1.get(0);
                float sortpositif2 = idealpositif2.get(0);
                float sortpositif3 = idealpositif3.get(0);
                
                //Mangmbila Nilai terbesar
                ArrayList<Float> idealnegatif1 = new ArrayList<>();
                ArrayList<Float> idealnegatif2 = new ArrayList<>();
                ArrayList<Float> idealnegatif3 = new ArrayList<>();
                for(Float n : bobotHarga){
                    idealnegatif1.add(n);
                }
                for(Float n : bobotWaktu){
                    idealnegatif2.add(n);
                }
                for(Float n : bobotJarak){
                    idealnegatif3.add(n);
                }
                Collections.sort(idealnegatif1, Collections.reverseOrder());
                Collections.sort(idealnegatif2, Collections.reverseOrder());
                Collections.sort(idealnegatif3, Collections.reverseOrder());
                float sortnegatif1 = idealnegatif1.get(0);
                float sortnegatif2 = idealnegatif2.get(0);
                float sortnegatif3 = idealnegatif3.get(0);
                
                //Solusi Ideal Dplus
                List<Float> hasil1 = new ArrayList<>();
                List<Float> hasil2 = new ArrayList<>();
                List<Float> hasil5 = new ArrayList<>();
                List<Float> Dplus = new ArrayList<>();
        
                for (int i = 0; i < bobotHarga.size(); i++) {
                    float pengurangan = bobotHarga.get(i) - sortpositif1;
                    float pangkat = pengurangan * pengurangan;
                    hasil1.add(pangkat);
                }
                for (int i = 0; i < bobotHarga.size(); i++) {
                    float pengurangan = bobotWaktu.get(i) - sortpositif2;
                    float pangkat = pengurangan * pengurangan;
                    hasil2.add(pangkat);
                }
                for (int i = 0; i < bobotJarak.size(); i++) {
                    float pengurangan = bobotJarak.get(i) - sortpositif3;
                    float pangkat = pengurangan * pengurangan;
                    hasil5.add(pangkat);
                }
                for (int i = 0; i < hasil1.size(); i++) {
                    float jumlah = hasil1.get(i) + hasil2.get(i) + hasil5.get(i);
                    float pangkat = (float) Math.sqrt(jumlah);
                    Dplus.add(pangkat);
                }
                //Solusi Ideal Dmin
                List<Float> hasil3 = new ArrayList<>();
                List<Float> hasil4 = new ArrayList<>();
                List<Float> hasil6 = new ArrayList<>();
                List<Float> Dmin = new ArrayList<>();
        
                for (int i = 0; i < bobotHarga.size(); i++) {
                    float pengurangan = bobotHarga.get(i) - sortnegatif1;
                    float pangkat = pengurangan * pengurangan;
                    hasil3.add(pangkat);
                }
                for (int i = 0; i < bobotHarga.size(); i++) {
                    float pengurangan = bobotWaktu.get(i) - sortnegatif2;
                    float pangkat = pengurangan * pengurangan;
                    hasil4.add(pangkat);
                }
                for (int i = 0; i < bobotJarak.size(); i++) {
                    float pengurangan = bobotJarak.get(i) - sortnegatif3;
                    float pangkat = pengurangan * pengurangan;
                    hasil6.add(pangkat);
                }
                for (int i = 0; i < hasil1.size(); i++) {
                    float jumlah = hasil3.get(i) + hasil4.get(i) + hasil6.get(i);
                    float pangkat = (float) Math.sqrt(jumlah);
                    Dmin.add(pangkat);
                }
                // Menghitung Laundry Paling Optimal
                List<Float> LaundryOptimal = new ArrayList<>();
                for (int i = 0; i < Dmin.size(); i++) {
                    float final1 = Dmin.get(i)/(Dplus.get(i) + Dmin.get(i));
                    LaundryOptimal.add(final1);
                }
        
                // Output hasil ranking laundry murah
                System.out.println("\n=== Hasil Rekomendasi Laundry Termurah  ===");
                float maxMurah = -1;
                int indexMurah = -1;
                for (int i = 0; i < LaundryOptimal.size(); i++) {
                    System.out.printf("%s : %.4f%n", namLaundry.get(i), LaundryOptimal.get(i));
                    if (LaundryOptimal.get(i) > maxMurah) {
                        maxMurah = LaundryOptimal.get(i);
                        indexMurah = i;
                    }
                }
                System.out.println("\nRekomendasi Laundry Paling Murah: " + namLaundry.get(indexMurah));
        
                break;
            }else if(laundrykotak.equals("cepat")){
                // Waktu tercepat, Harga, dan Jarak
                ArrayList<Float> fungsiA = new ArrayList<>();
                ArrayList<Float> fungsiB = new ArrayList<>();
                ArrayList<Float> fungsiC2 = new ArrayList<>();
                ArrayList<Float> normalitasA = new ArrayList<>();
                ArrayList<Float> normalitasB = new ArrayList<>();
                ArrayList<Float> normalitasC2 = new ArrayList<>();
                ArrayList<Float> bobotWaktuMin = new ArrayList<>();
                ArrayList<Float> bobotHargaMax = new ArrayList<>();
                ArrayList<Float> bobotJarakC = new ArrayList<>();
                
                for (Integer n : minWaktu) {
                    float kuadratA = n * n;
                    fungsiA.add(kuadratA);
                }
                for (Integer n : maxHarga) {
                    float kuadratB = n * n;
                    fungsiB.add(kuadratB);
                }
                for (Integer n : jaraklaundry) {
                    float kuadratC2 = n * n;
                    fungsiC2.add(kuadratC2);
                }
                
                float totalA = 0;
                float totalB = 0;
                float totalC2 = 0;
                
                for (float x : fungsiA) {
                    totalA += x;
                }
                for (float x : fungsiB) {
                    totalB += x;
                }
                for (float x : fungsiC2) {
                    totalC2 += x;
                }
                
                float akarA = (float) Math.sqrt(totalA);
                float akarB = (float) Math.sqrt(totalB);
                float akarC2 = (float) Math.sqrt(totalC2);
                
                for (Integer n : minWaktu) {
                    float bagi = n / akarA;
                    normalitasA.add(bagi);
                }
                for (Integer n : maxHarga) {
                    float bagi = n / akarB;
                    normalitasB.add(bagi);
                }
                for (Integer n : jaraklaundry) {
                    float bagi = n / akarC2;
                    normalitasC2.add(bagi);
                }
                
                for (Float n : normalitasA) {
                    float bagi = n * 0.55f;
                    bobotWaktuMin.add(bagi);
                }
                for (Float n : normalitasB) {
                    float bagi = n * 0.25f;
                    bobotHargaMax.add(bagi);
                }
                for (Float n : normalitasC2) {
                    float bagi = n * 0.20f;
                    bobotJarakC.add(bagi);
                }
                
                // Mengambil Nilai terkecil (Ideal Positif)
                ArrayList<Float> idealpositifA = new ArrayList<>();
                ArrayList<Float> idealpositifB = new ArrayList<>();
                ArrayList<Float> idealpositifC2 = new ArrayList<>();
                for (Float n : bobotWaktuMin) {
                    idealpositifA.add(n);
                }
                for (Float n : bobotHargaMax) {
                    idealpositifB.add(n);
                }
                for (Float n : bobotJarakC) {
                    idealpositifC2.add(n);
                }
                Collections.sort(idealpositifA);
                Collections.sort(idealpositifB);
                Collections.sort(idealpositifC2);
                float sortpositifA = idealpositifA.get(0);
                float sortpositifB = idealpositifB.get(0);
                float sortpositifC2 = idealpositifC2.get(0);
                
                // Mengambil Nilai terbesar (Ideal Negatif)
                ArrayList<Float> idealnegatifA = new ArrayList<>();
                ArrayList<Float> idealnegatifB = new ArrayList<>();
                ArrayList<Float> idealnegatifC2 = new ArrayList<>();
                for (Float n : bobotWaktuMin) {
                    idealnegatifA.add(n);
                }
                for (Float n : bobotHargaMax) {
                    idealnegatifB.add(n);
                }
                for (Float n : bobotJarakC) {
                    idealnegatifC2.add(n);
                }
                Collections.sort(idealnegatifA, Collections.reverseOrder());
                Collections.sort(idealnegatifB, Collections.reverseOrder());
                Collections.sort(idealnegatifC2, Collections.reverseOrder());
                float sortnegatifA = idealnegatifA.get(0);
                float sortnegatifB = idealnegatifB.get(0);
                float sortnegatifC2 = idealnegatifC2.get(0);
                
                // Solusi Ideal Dplus
                List<Float> hasilA = new ArrayList<>();
                List<Float> hasilB = new ArrayList<>();
                List<Float> hasilE = new ArrayList<>();
                List<Float> DplusB = new ArrayList<>();
                
                for (int i = 0; i < bobotWaktuMin.size(); i++) {
                    float pengurangan = bobotWaktuMin.get(i) - sortpositifA;
                    float pangkat = pengurangan * pengurangan;
                    hasilA.add(pangkat);
                }
                for (int i = 0; i < bobotHargaMax.size(); i++) {
                    float pengurangan = bobotHargaMax.get(i) - sortpositifB;
                    float pangkat = pengurangan * pengurangan;
                    hasilB.add(pangkat);
                }
                for (int i = 0; i < bobotJarakC.size(); i++) {
                    float pengurangan = bobotJarakC.get(i) - sortpositifC2;
                    float pangkat = pengurangan * pengurangan;
                    hasilE.add(pangkat);
                }
                for (int i = 0; i < hasilA.size(); i++) {
                    float jumlah = hasilA.get(i) + hasilB.get(i) + hasilE.get(i);
                    float pangkat = (float) Math.sqrt(jumlah);
                    DplusB.add(pangkat);
                }
                
                // Solusi Ideal Dmin
                List<Float> hasilC = new ArrayList<>();
                List<Float> hasilD = new ArrayList<>();
                List<Float> hasilF = new ArrayList<>();
                List<Float> DminB = new ArrayList<>();
                
                for (int i = 0; i < bobotWaktuMin.size(); i++) {
                    float pengurangan = bobotWaktuMin.get(i) - sortnegatifA;
                    float pangkat = pengurangan * pengurangan;
                    hasilC.add(pangkat);
                }
                for (int i = 0; i < bobotHargaMax.size(); i++) {
                    float pengurangan = bobotHargaMax.get(i) - sortnegatifB;
                    float pangkat = pengurangan * pengurangan;
                    hasilD.add(pangkat);
                }
                for (int i = 0; i < bobotJarakC.size(); i++) {
                    float pengurangan = bobotJarakC.get(i) - sortnegatifC2;
                    float pangkat = pengurangan * pengurangan;
                    hasilF.add(pangkat);
                }
                for (int i = 0; i < hasilC.size(); i++) {
                    float jumlah = hasilC.get(i) + hasilD.get(i) + hasilF.get(i);
                    float pangkat = (float) Math.sqrt(jumlah);
                    DminB.add(pangkat);
                }
                
                // Menghitung Laundry Paling Optimal
                List<Float> LaundryOptimalB = new ArrayList<>();
                for (int i = 0; i < DminB.size(); i++) {
                    float finalB = DminB.get(i) / (DplusB.get(i) + DminB.get(i));
                    LaundryOptimalB.add(finalB);
                }
        
                // Output hasil ranking laundry cepat
                System.out.println("\n=== Hasil Rekomendasi Laundry Tercepat  ===");
                float maxCepat = -1;
                int indexCepat = -1;
                for (int i = 0; i < LaundryOptimalB.size(); i++) {
                    System.out.printf("%s : %.4f%n", namLaundry.get(i), LaundryOptimalB.get(i));
                    if (LaundryOptimalB.get(i) > maxCepat) {
                        maxCepat = LaundryOptimalB.get(i);
                        indexCepat = i;
                    }
                }
                System.out.println("\nRekomendasi Laundry Paling Cepat: " + namLaundry.get(indexCepat));
                
                break;
            }else{
                System.out.println("Tidak ada pilihan laundry tersebut");
            }
        }
    }
}