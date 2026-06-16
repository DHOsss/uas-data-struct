import java.util.*;

public class Main {

    // ============================================================
    //   INISIALISASI DATA 114 STASIUN KERETA JABODETABEK
    // ============================================================
    static Graph buildGraph() {
        Station[] stations = {
            // ── 0-24: KRL Lin Bogor (Jakarta Kota → Bogor) ──────────────
            new Station(  0, "Jakarta Kota",           "KRL Bogor/Cikarang"),
            new Station(  1, "Jayakarta",               "KRL Bogor"),
            new Station(  2, "Mangga Besar",            "KRL Bogor"),
            new Station(  3, "Sawah Besar",             "KRL Bogor"),
            new Station(  4, "Juanda",                  "KRL Bogor"),
            new Station(  5, "Gambir",                  "KRL Bogor"),
            new Station(  6, "Gondangdia",              "KRL Bogor"),
            new Station(  7, "Cikini",                  "KRL Bogor"),
            new Station(  8, "Manggarai",               "KRL Bogor/Cikarang"),
            new Station(  9, "Tebet",                   "KRL Bogor"),
            new Station( 10, "Cawang",                  "KRL Bogor"),
            new Station( 11, "Duren Kalibata",          "KRL Bogor"),
            new Station( 12, "Pasar Minggu Baru",       "KRL Bogor"),
            new Station( 13, "Pasar Minggu",            "KRL Bogor"),
            new Station( 14, "Tanjung Barat",           "KRL Bogor"),
            new Station( 15, "Lenteng Agung",           "KRL Bogor"),
            new Station( 16, "Universitas Pancasila",   "KRL Bogor"),
            new Station( 17, "Universitas Indonesia",   "KRL Bogor"),
            new Station( 18, "Pondok Cina",             "KRL Bogor"),
            new Station( 19, "Depok Baru",              "KRL Bogor"),
            new Station( 20, "Depok",                   "KRL Bogor"),
            new Station( 21, "Citayam",                 "KRL Bogor/Nambo"),
            new Station( 22, "Bojong Gede",             "KRL Bogor"),
            new Station( 23, "Cilebut",                 "KRL Bogor"),
            new Station( 24, "Bogor",                   "KRL Bogor"),
            // ── 25-26: KRL Lin Nambo (cabang dari Citayam) ──────────────
            new Station( 25, "Cibinong",                "KRL Nambo"),
            new Station( 26, "Nambo",                   "KRL Nambo"),
            // ── 27-38: KRL Lin Cikarang (sisi timur) ────────────────────
            new Station( 27, "Matraman",                "KRL Cikarang"),
            new Station( 28, "Jatinegara",              "KRL Cikarang"),
            new Station( 29, "Klender Baru",            "KRL Cikarang"),
            new Station( 30, "Buaran",                  "KRL Cikarang"),
            new Station( 31, "Klender",                 "KRL Cikarang"),
            new Station( 32, "Cakung",                  "KRL Cikarang"),
            new Station( 33, "Kranji",                  "KRL Cikarang"),
            new Station( 34, "Bekasi",                  "KRL Cikarang"),
            new Station( 35, "Bekasi Timur",            "KRL Cikarang"),
            new Station( 36, "Tambun",                  "KRL Cikarang"),
            new Station( 37, "Cibitung",                "KRL Cikarang"),
            new Station( 38, "Cikarang",                "KRL Cikarang"),
            // ── 39-46: KRL Lin Cikarang (sisi barat) ────────────────────
            new Station( 39, "Sudirman",                "KRL Cikarang"),
            new Station( 40, "Karet",                   "KRL Cikarang"),
            new Station( 41, "Tanah Abang",             "KRL Cikarang/Rangkasbitung"),
            new Station( 42, "Duri",                    "KRL Cikarang/Tangerang"),
            new Station( 43, "Angke",                   "KRL Cikarang"),
            new Station( 44, "Kemayoran",               "KRL Cikarang"),
            new Station( 45, "Rajawali",                "KRL Cikarang"),
            new Station( 46, "Kampung Bandan",          "KRL Cikarang/Tanjung Priok"),
            // ── 47-63: KRL Lin Rangkasbitung ─────────────────────────────
            new Station( 47, "Palmerah",                "KRL Rangkasbitung"),
            new Station( 48, "Kebayoran",               "KRL Rangkasbitung"),
            new Station( 49, "Pondok Ranji",            "KRL Rangkasbitung"),
            new Station( 50, "Sudimara",                "KRL Rangkasbitung"),
            new Station( 51, "Rawa Buntu",              "KRL Rangkasbitung"),
            new Station( 52, "Serpong",                 "KRL Rangkasbitung"),
            new Station( 53, "Cisauk",                  "KRL Rangkasbitung"),
            new Station( 54, "Cicayur",                 "KRL Rangkasbitung"),
            new Station( 55, "Parung Panjang",          "KRL Rangkasbitung"),
            new Station( 56, "Cilejit",                 "KRL Rangkasbitung"),
            new Station( 57, "Daru",                    "KRL Rangkasbitung"),
            new Station( 58, "Tenjo",                   "KRL Rangkasbitung"),
            new Station( 59, "Tigaraksa",               "KRL Rangkasbitung"),
            new Station( 60, "Cikoya",                  "KRL Rangkasbitung"),
            new Station( 61, "Maja",                    "KRL Rangkasbitung"),
            new Station( 62, "Cikabayan",               "KRL Rangkasbitung"),
            new Station( 63, "Rangkasbitung",           "KRL Rangkasbitung"),
            // ── 64-73: KRL Lin Tangerang ─────────────────────────────────
            new Station( 64, "Grogol",                  "KRL Tangerang"),
            new Station( 65, "Pesing",                  "KRL Tangerang"),
            new Station( 66, "Taman Kota",              "KRL Tangerang"),
            new Station( 67, "Bojong Indah",            "KRL Tangerang"),
            new Station( 68, "Rawa Buaya",              "KRL Tangerang"),
            new Station( 69, "Kalideres",               "KRL Tangerang"),
            new Station( 70, "Poris",                   "KRL Tangerang"),
            new Station( 71, "Batu Ceper",              "KRL Tangerang"),
            new Station( 72, "Tanah Tinggi",            "KRL Tangerang"),
            new Station( 73, "Tangerang",               "KRL Tangerang"),
            // ── 74-75: KRL Lin Tanjung Priok ─────────────────────────────
            new Station( 74, "Ancol",                   "KRL Tanjung Priok"),
            new Station( 75, "Tanjung Priok",           "KRL Tanjung Priok"),
            // ── 76-88: MRT Jakarta (Jalur Utara-Selatan) ─────────────────
            new Station( 76, "Lebak Bulus",             "MRT Jakarta"),
            new Station( 77, "Fatmawati",               "MRT Jakarta"),
            new Station( 78, "Cipete Raya",             "MRT Jakarta"),
            new Station( 79, "Haji Nawi",               "MRT Jakarta"),
            new Station( 80, "Blok A",                  "MRT Jakarta"),
            new Station( 81, "Blok M",                  "MRT Jakarta"),
            new Station( 82, "Sisingamangaraja",        "MRT Jakarta"),
            new Station( 83, "Senayan",                 "MRT Jakarta"),
            new Station( 84, "Istora",                  "MRT Jakarta"),
            new Station( 85, "Benhil",                  "MRT Jakarta"),
            new Station( 86, "Setiabudi MRT",           "MRT Jakarta"),
            new Station( 87, "Dukuh Atas",              "MRT Jakarta/LRT Jabodebek"),
            new Station( 88, "Bundaran HI",             "MRT Jakarta"),
            // ── 89-95: LRT Jakarta (Lin 1) ───────────────────────────────
            new Station( 89, "Pegangsaan Dua",          "LRT Jakarta"),
            new Station( 90, "Kelapa Gading",           "LRT Jakarta"),
            new Station( 91, "Boulevard Utara",         "LRT Jakarta"),
            new Station( 92, "Boulevard Selatan",       "LRT Jakarta"),
            new Station( 93, "Pulomas",                 "LRT Jakarta"),
            new Station( 94, "Equestrian",              "LRT Jakarta"),
            new Station( 95, "Velodrome",               "LRT Jakarta"),
            // ── 96-108: LRT Jabodebek (Lin Utama) ────────────────────────
            new Station( 96, "Setiabudi LRT",           "LRT Jabodebek"),
            new Station( 97, "Rasuna Said",             "LRT Jabodebek"),
            new Station( 98, "Kuningan",                "LRT Jabodebek"),
            new Station( 99, "Pancoran Mas",            "LRT Jabodebek"),
            new Station(100, "Cikoko",                  "LRT Jabodebek"),
            new Station(101, "Ciliwung",                "LRT Jabodebek"),
            new Station(102, "Cawang UKI",              "LRT Jabodebek"),
            new Station(103, "Halim",                   "LRT Jabodebek"),
            new Station(104, "Jati Bening Baru",        "LRT Jabodebek"),
            new Station(105, "Cikunir 1",               "LRT Jabodebek"),
            new Station(106, "Cikunir 2",               "LRT Jabodebek"),
            new Station(107, "Bekasi Barat",            "LRT Jabodebek"),
            new Station(108, "Jatimulya",               "LRT Jabodebek"),
            // ── 109-113: LRT Jabodebek (Cabang Depok) ────────────────────
            new Station(109, "Ciracas",                 "LRT Jabodebek"),
            new Station(110, "Kampung Rambutan",        "LRT Jabodebek"),
            new Station(111, "Cipayung",                "LRT Jabodebek"),
            new Station(112, "Cibubur",                 "LRT Jabodebek"),
            new Station(113, "Harjamukti",              "LRT Jabodebek"),
        };

        Graph g = new Graph(stations);

        // ── KRL Lin Bogor ──────────────────────────────────────────────
        // Sumber jarak: Wikipedia "KAI Commuter Bogor Line"
        //   https://en.wikipedia.org/wiki/KAI_Commuter_Bogor_Line
        // Waktu total: GAPEKA 2025 = 85 menit untuk 54,8 km
        //   https://kci.id/informasi-publik/berita/gapeka-2025-...
        // Rumus: menit = round(jarak_km x 85/54.8), minimum 2 menit
        g.addEdge( 0,  1, 2); g.addEdge( 1,  2, 3); g.addEdge( 2,  3, 2); g.addEdge( 3,  4, 2);
        g.addEdge( 4,  5, 2); g.addEdge( 5,  6, 2); g.addEdge( 6,  7, 3); g.addEdge( 7,  8, 3);
        g.addEdge( 8,  9, 4); g.addEdge( 9, 10, 3); g.addEdge(10, 11, 3); g.addEdge(11, 12, 2);
        g.addEdge(12, 13, 3); g.addEdge(13, 14, 5); g.addEdge(14, 15, 4); g.addEdge(15, 16, 2);
        g.addEdge(16, 17, 3); g.addEdge(17, 18, 2); g.addEdge(18, 19, 4); g.addEdge(19, 20, 3);
        g.addEdge(20, 21, 8); g.addEdge(21, 22, 8); g.addEdge(22, 23, 7); g.addEdge(23, 24,11);

        // ── Cabang Nambo (dari Citayam) ────────────────────────────────
        // Sumber: Wikipedia "KAI Commuter Bogor Line" – Cibinong 44,7 km & Nambo 51,0 km dari JKT
        g.addEdge(21, 25, 10);
        g.addEdge(25, 26, 10);

        // ── KRL Lin Cikarang – sisi timur (Manggarai → Cikarang) ───────
        // Sumber: estimasi berdasarkan peta KCI (data km per-stasiun belum tersedia di Wikipedia)
        //   https://id.wikipedia.org/wiki/Lin_Cikarang_(KRL_Commuter_Line)
        g.addEdge( 8, 27, 3); g.addEdge(27, 28, 3); g.addEdge(28, 29, 3); g.addEdge(29, 30, 3);
        g.addEdge(30, 31, 3); g.addEdge(31, 32, 4); g.addEdge(32, 33, 4); g.addEdge(33, 34, 3);
        g.addEdge(34, 35, 5); g.addEdge(35, 36, 5); g.addEdge(36, 37, 5); g.addEdge(37, 38, 5);

        // ── KRL Lin Cikarang – sisi barat (Manggarai → Jakarta Kota) ───
        // Sumber jarak: Wikipedia "KAI Commuter Loop Line"
        //   https://en.wikipedia.org/wiki/KAI_Commuter_Loop_Line
        // Rumus: menit = round(jarak_km x 1.55), minimum 2 menit
        g.addEdge( 8, 39, 5); g.addEdge(39, 40, 2); g.addEdge(40, 41, 3);
        g.addEdge(41, 42, 6); g.addEdge(42, 43, 2); g.addEdge(43, 44, 5);
        g.addEdge(44, 45, 2); g.addEdge(45, 46, 3); g.addEdge(46,  0, 2);

        // ── KRL Lin Rangkasbitung (dari Tanah Abang) ───────────────────
        // Sumber jarak: Wikipedia "KAI Commuter Rangkasbitung Line"
        //   https://en.wikipedia.org/wiki/KAI_Commuter_Rangkasbitung_Line
        // Waktu total: GAPEKA 2025 = 98 menit untuk 72,8 km
        // Rumus: menit = round(jarak_km x 98/72.8), minimum 2 menit
        // Catatan: Jurangmangu (km 15,3) dan Jatake tidak ada di data stasiun, jarak digabung
        g.addEdge(41, 47, 4); g.addEdge(47, 48, 5); g.addEdge(48, 49, 8); g.addEdge(49, 50, 6);
        g.addEdge(50, 51, 6); g.addEdge(51, 52, 3); g.addEdge(52, 53, 2); g.addEdge(53, 54, 3);
        g.addEdge(54, 55, 8); g.addEdge(55, 56, 9); g.addEdge(56, 57, 4); g.addEdge(57, 58, 5);
        g.addEdge(58, 59, 4); g.addEdge(59, 60, 4); g.addEdge(60, 61, 2); g.addEdge(61, 62,12);
        g.addEdge(62, 63,12);

        // ── KRL Lin Tangerang (dari Duri) ─────────────────────────────
        // Sumber: Wikipedia "Lin Tangerang (KRL Commuter Line)" – total 19,3 km / 10 segmen
        //   https://id.wikipedia.org/wiki/Lin_Tangerang_(KRL_Commuter_Line)
        // Waktu estimasi: ~33 menit (rata-rata 3,3 mnt/segmen)
        g.addEdge(42, 64, 3); g.addEdge(64, 65, 3); g.addEdge(65, 66, 3); g.addEdge(66, 67, 3);
        g.addEdge(67, 68, 3); g.addEdge(68, 69, 4); g.addEdge(69, 70, 4); g.addEdge(70, 71, 4);
        g.addEdge(71, 72, 3); g.addEdge(72, 73, 3);

        // ── KRL Lin Tanjung Priok (dari Kampung Bandan) ───────────────
        // Sumber: estimasi berdasarkan peta KCI
        //   https://id.wikipedia.org/wiki/Commuter_Line_Tanjung_Priuk
        g.addEdge(46, 74, 5);
        g.addEdge(74, 75, 5);

        // ── MRT Jakarta (Jalur Utara-Selatan) ─────────────────────────
        // Sumber: Wikipedia "Jakarta MRT" – total 15,7 km / 12 segmen
        //   https://en.wikipedia.org/wiki/Jakarta_MRT
        // Waktu tempuh Lebak Bulus → Bundaran HI ≈ 30 menit (avg 2,5 mnt/segmen)
        g.addEdge(76, 77, 3); g.addEdge(77, 78, 2); g.addEdge(78, 79, 2); g.addEdge(79, 80, 2);
        g.addEdge(80, 81, 2); g.addEdge(81, 82, 2); g.addEdge(82, 83, 2); g.addEdge(83, 84, 2);
        g.addEdge(84, 85, 2); g.addEdge(85, 86, 2); g.addEdge(86, 87, 2); g.addEdge(87, 88, 2);

        // ── Transfer: Dukuh Atas MRT ↔ Sudirman KRL ───────────────────
        g.addEdge(87, 39, 3);

        // ── LRT Jakarta Lin 1 ──────────────────────────────────────────
        g.addEdge(89, 90, 4); g.addEdge(90, 91, 3); g.addEdge(91, 92, 2);
        g.addEdge(92, 93, 3); g.addEdge(93, 94, 3); g.addEdge(94, 95, 3);

        // ── Transfer: Pegangsaan Dua LRT Jakarta ↔ Kemayoran KRL ──────
        g.addEdge(89, 44, 5);

        // ── LRT Jabodebek – Lin Utama ──────────────────────────────────
        g.addEdge(87, 96, 3);
        g.addEdge(96, 97, 3); g.addEdge(97, 98, 3); g.addEdge(98, 99, 3); g.addEdge(99,100, 3);
        g.addEdge(100,101, 3); g.addEdge(101,102, 3); g.addEdge(102,103, 5); g.addEdge(103,104, 5);
        g.addEdge(104,105, 5); g.addEdge(105,106, 3); g.addEdge(106,107, 4); g.addEdge(107,108, 5);

        // ── LRT Jabodebek – Cabang Depok (dari Cawang UKI) ────────────
        g.addEdge(102,109, 5); g.addEdge(109,110, 4); g.addEdge(110,111, 4);
        g.addEdge(111,112, 5); g.addEdge(112,113, 5);

        // ── Transfer antar moda ────────────────────────────────────────
        g.addEdge( 10, 102, 5);  // Cawang KRL ↔ Cawang UKI LRT
        g.addEdge( 34, 107, 8);  // Bekasi KRL ↔ Bekasi Barat LRT

        return g;
    }

    // ============================================================
    //   UTILITAS TAMPILAN
    // ============================================================
    static void printHeader() {
        System.out.println("============================================================");
        System.out.println("   SISTEM NAVIGASI STASIUN KERETA JABODETABEK");
        System.out.println("   Struktur Data Graf & Algoritma Dijkstra");
        System.out.println("============================================================");
    }

    static void printMenu(Graph g) {
        System.out.println();
        System.out.printf("Total Stasiun : %d | Total Koneksi : %d%n",
                          g.getNumVertices(), g.getEdgeCount());
        System.out.println("------------------------------------------------------------");
        System.out.println(" [1] Tampilkan Semua Stasiun");
        System.out.println(" [2] Cari Jalur Terpendek Antar Stasiun (Dijkstra)");
        System.out.println(" [3] Telusuri Jaringan dari Stasiun (BFS)");
        System.out.println(" [4] Telusuri Jaringan dari Stasiun (DFS)");
        System.out.println(" [5] Tampilkan Stasiun Tetangga");
        System.out.println(" [6] Statistik Graf");
        System.out.println(" [7] Cari Stasiun Berdasarkan Nama");
        System.out.println(" [0] Keluar");
        System.out.println("------------------------------------------------------------");
        System.out.print("Masukkan pilihan: ");
    }

    static int inputStasiunId(Scanner sc, Graph g, String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        try {
            int id = Integer.parseInt(line);
            if (id < 0 || id >= g.getNumVertices()) {
                System.out.println("ID stasiun tidak valid. Masukkan antara 0 - "
                                   + (g.getNumVertices() - 1));
                return -1;
            }
            return id;
        } catch (NumberFormatException e) {
            // Coba cari berdasarkan nama
            String query = line.toLowerCase();
            for (Station s : g.getAllStations()) {
                if (s.getName().toLowerCase().contains(query)) {
                    System.out.println("  → Ditemukan: " + s);
                    return s.getId();
                }
            }
            System.out.println("Stasiun tidak ditemukan. Gunakan ID atau nama yang tepat.");
            return -1;
        }
    }

    // ============================================================
    //   FITUR 1 – Tampilkan semua stasiun
    // ============================================================
    static void tampilkanSemuaStasiun(Graph g) {
        System.out.println("\n=== DAFTAR SEMUA STASIUN ===");
        String[] labels = {
            "KRL Lin Bogor", "KRL Lin Nambo", "KRL Lin Cikarang (Timur)",
            "KRL Lin Cikarang (Barat)", "KRL Lin Rangkasbitung", "KRL Lin Tangerang",
            "KRL Lin Tanjung Priok", "MRT Jakarta", "LRT Jakarta", "LRT Jabodebek"
        };
        int[][] ranges = {
            {0,24}, {25,26}, {27,38}, {39,46}, {47,63},
            {64,73}, {74,75}, {76,88}, {89,95}, {96,113}
        };
        for (int g2 = 0; g2 < labels.length; g2++) {
            System.out.println("\n  ── " + labels[g2] + " ──");
            for (int i = ranges[g2][0]; i <= ranges[g2][1]; i++) {
                System.out.println("  " + g.getStation(i));
            }
        }
    }

    // ============================================================
    //   UTILITAS – jalur aktif di rute (filter label sesuai arah)
    // ============================================================
    static List<String> parseLines(String lineField) {
        List<String> result = new ArrayList<>();
        if (!lineField.contains("/")) { result.add(lineField); return result; }
        String[] parts = lineField.split("/");
        String first = parts[0].trim();
        result.add(first);
        String prefix = first.split(" ")[0]; // "KRL", "MRT", "LRT"
        for (int i = 1; i < parts.length; i++) {
            String p = parts[i].trim();
            if (p.startsWith("KRL") || p.startsWith("MRT") || p.startsWith("LRT"))
                result.add(p);
            else
                result.add(prefix + " " + p);
        }
        return result;
    }

    static String getActiveLineLabel(Graph g, List<Integer> path, int i) {
        Station s = g.getStation(path.get(i));
        List<String> myLines = parseLines(s.getLine());
        if (myLines.size() == 1) return s.getLine();
        // Cocokkan dengan stasiun berikutnya (kecuali stasiun terakhir)
        if (i < path.size() - 1) {
            List<String> nextLines = parseLines(g.getStation(path.get(i + 1)).getLine());
            List<String> match = new ArrayList<>(myLines);
            match.retainAll(nextLines);
            if (!match.isEmpty()) return match.get(0);
        }
        // Cocokkan dengan stasiun sebelumnya (untuk stasiun terakhir atau transfer antar moda)
        if (i > 0) {
            List<String> prevLines = parseLines(g.getStation(path.get(i - 1)).getLine());
            List<String> match = new ArrayList<>(myLines);
            match.retainAll(prevLines);
            if (!match.isEmpty()) return match.get(0);
        }
        return s.getLine();
    }

    // ============================================================
    //   FITUR 2 – Cari jalur terpendek (Dijkstra)
    // ============================================================
    static void cariJalurTerpendek(Scanner sc, Graph g) {
        System.out.println("\n=== CARI JALUR TERPENDEK (DIJKSTRA) ===");
        System.out.println("Masukkan ID atau nama stasiun (ketik sebagian nama juga bisa)");

        int src = inputStasiunId(sc, g, "Stasiun asal    : ");
        if (src < 0) return;
        int dst = inputStasiunId(sc, g, "Stasiun tujuan  : ");
        if (dst < 0) return;

        if (src == dst) {
            System.out.println("Stasiun asal dan tujuan sama!");
            return;
        }

        List<Integer> path = g.shortestPath(src, dst);

        if (path.isEmpty()) {
            System.out.println("Tidak ada jalur yang menghubungkan kedua stasiun.");
            return;
        }

        System.out.println("\n+-----------------------------------------------------------+");
        System.out.printf ("|  Jalur: %-25s -> %-22s|%n",
                            g.getStation(src).getName(), g.getStation(dst).getName());
        System.out.println("+-----------------------------------------------------------+");

        int totalWaktu = 0;
        for (int i = 0; i < path.size(); i++) {
            Station s = g.getStation(path.get(i));
            String activeLabel = getActiveLineLabel(g, path, i);
            String displayLabel = activeLabel;
            if (i > 0 && i < path.size() - 1
                    && !activeLabel.equals(getActiveLineLabel(g, path, i - 1))) {
                displayLabel = getActiveLineLabel(g, path, i - 1) + " -> " + activeLabel;
            }
            System.out.printf("  [%3d] %-35s (%s)%n", s.getId(), s.getName(), displayLabel);
            if (i < path.size() - 1) {
                int w = g.getEdgeWeight(path.get(i), path.get(i + 1));
                totalWaktu += w;
                System.out.printf("        |  %d menit%n", w);
            }
        }
        System.out.println("  ----------------------------------------------------------");
        System.out.printf ("  Total perjalanan : %d stasiun  |  %d menit (~%d jam %d menit)%n",
                           path.size(), totalWaktu, totalWaktu / 60, totalWaktu % 60);
    }

    // ============================================================
    //   FITUR 3 – BFS
    // ============================================================
    static void penelusuranBFS(Scanner sc, Graph g) {
        System.out.println("\n=== PENELUSURAN BFS (Breadth-First Search) ===");
        int src = inputStasiunId(sc, g, "Stasiun awal: ");
        if (src < 0) return;

        List<Integer> result = g.bfs(src);
        System.out.println("\nUrutan kunjungan BFS dari " + g.getStation(src).getName() + ":");
        System.out.println("(stasiun dikunjungi dari yang paling dekat terlebih dahulu)");
        System.out.println();
        for (int i = 0; i < result.size(); i++) {
            System.out.printf("  %3d. %s%n", i + 1, g.getStation(result.get(i)));
        }
        System.out.printf("%nTotal stasiun dapat dicapai: %d%n", result.size());
    }

    // ============================================================
    //   FITUR 4 – DFS
    // ============================================================
    static void penelusuranDFS(Scanner sc, Graph g) {
        System.out.println("\n=== PENELUSURAN DFS (Depth-First Search) ===");
        int src = inputStasiunId(sc, g, "Stasiun awal: ");
        if (src < 0) return;

        List<Integer> result = g.dfs(src);
        System.out.println("\nUrutan kunjungan DFS dari " + g.getStation(src).getName() + ":");
        System.out.println("(stasiun dikunjungi secara mendalam sebelum berpindah jalur)");
        System.out.println();
        for (int i = 0; i < result.size(); i++) {
            System.out.printf("  %3d. %s%n", i + 1, g.getStation(result.get(i)));
        }
        System.out.printf("%nTotal stasiun dapat dicapai: %d%n", result.size());
    }

    // ============================================================
    //   FITUR 5 – Tampilkan tetangga
    // ============================================================
    static void tampilkanTetangga(Scanner sc, Graph g) {
        System.out.println("\n=== STASIUN TETANGGA ===");
        int id = inputStasiunId(sc, g, "Masukkan ID stasiun: ");
        if (id < 0) return;

        Station s = g.getStation(id);
        System.out.println("\nTetangga stasiun: " + s);
        System.out.println("Derajat (degree): " + g.degree(id));
        System.out.println();
        List<Graph.Edge> neighbors = g.getNeighbors(id);
        for (Graph.Edge e : neighbors) {
            System.out.printf("  → %-40s (%d menit)%n",
                g.getStation(e.destination), e.weight);
        }
    }

    // ============================================================
    //   FITUR 6 – Statistik Graf
    // ============================================================
    static void statistikGraf(Graph g) {
        System.out.println("\n=== STATISTIK GRAF ===");
        System.out.printf("Jumlah vertex (stasiun)  : %d%n", g.getNumVertices());
        System.out.printf("Jumlah edge (koneksi)    : %d%n", g.getEdgeCount());
        System.out.printf("Graf terhubung           : %s%n", g.isConnected() ? "Ya" : "Tidak");

        int maxDeg = 0, minDeg = Integer.MAX_VALUE;
        int sumDeg = 0;
        Station maxStation = null, minStation = null;
        for (Station s : g.getAllStations()) {
            int d = g.degree(s.getId());
            sumDeg += d;
            if (d > maxDeg) { maxDeg = d; maxStation = s; }
            if (d < minDeg) { minDeg = d; minStation = s; }
        }
        double avgDeg = (double) sumDeg / g.getNumVertices();
        System.out.printf("Derajat rata-rata        : %.2f%n", avgDeg);
        System.out.printf("Derajat tertinggi        : %d  → %s%n", maxDeg, maxStation != null ? maxStation.getName() : "-");
        System.out.printf("Derajat terendah         : %d  → %s%n", minDeg, minStation != null ? minStation.getName() : "-");

        // Hitung distribusi jalur
        System.out.println("\nJumlah stasiun per jalur:");
        String[] labels = {
            "KRL Bogor", "KRL Nambo", "KRL Cikarang",
            "KRL Rangkasbitung", "KRL Tangerang", "KRL Tanjung Priok",
            "MRT Jakarta", "LRT Jakarta", "LRT Jabodebek"
        };
        int[] counts = new int[labels.length];
        for (Station s : g.getAllStations()) {
            String ln = s.getLine();
            if (ln.contains("Bogor"))        counts[0]++;
            if (ln.contains("Nambo"))        counts[1]++;
            if (ln.contains("Cikarang"))     counts[2]++;
            if (ln.contains("Rangkasbitung"))counts[3]++;
            if (ln.contains("Tangerang"))    counts[4]++;
            if (ln.contains("Tanjung Priok"))counts[5]++;
            if (ln.contains("MRT"))          counts[6]++;
            if (ln.contains("LRT Jakarta"))  counts[7]++;
            if (ln.contains("LRT Jabodebek"))counts[8]++;
        }
        for (int i = 0; i < labels.length; i++) {
            System.out.printf("  %-22s : %d%n", labels[i], counts[i]);
        }
    }

    // ============================================================
    //   FITUR 7 – Cari stasiun berdasarkan nama
    // ============================================================
    static void cariStasiun(Scanner sc, Graph g) {
        System.out.println("\n=== CARI STASIUN ===");
        System.out.print("Masukkan nama stasiun (sebagian nama): ");
        String query = sc.nextLine().trim().toLowerCase();

        List<Station> found = new ArrayList<>();
        for (Station s : g.getAllStations()) {
            if (s.getName().toLowerCase().contains(query)) {
                found.add(s);
            }
        }
        if (found.isEmpty()) {
            System.out.println("Tidak ditemukan stasiun dengan nama \"" + query + "\".");
        } else {
            System.out.println("\nHasil pencarian (" + found.size() + " ditemukan):");
            for (Station s : found) {
                System.out.println("  " + s);
            }
        }
    }

    // ============================================================
    //   MAIN
    // ============================================================
    public static void main(String[] args) {
        Graph g = buildGraph();
        Scanner sc = new Scanner(System.in);

        printHeader();
        System.out.printf("%nGraf berhasil dimuat: %d stasiun, %d koneksi.%n",
                          g.getNumVertices(), g.getEdgeCount());

        boolean running = true;
        while (running) {
            printMenu(g);
            String input = sc.nextLine().trim();

            switch (input) {
                case "1": tampilkanSemuaStasiun(g);        break;
                case "2": cariJalurTerpendek(sc, g);       break;
                case "3": penelusuranBFS(sc, g);           break;
                case "4": penelusuranDFS(sc, g);           break;
                case "5": tampilkanTetangga(sc, g);        break;
                case "6": statistikGraf(g);                break;
                case "7": cariStasiun(sc, g);              break;
                case "0":
                    System.out.println("\nTerima kasih. Program selesai.");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }

            if (running) {
                System.out.println("\nTekan Enter untuk kembali ke menu...");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
