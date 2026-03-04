public class OnePieceLinkedList {

    // Node Class (Island)
    static class Island {
        String name;
        Island next;

        // Constructor
        public Island(String name) {
            this.name = name;
            this.next = null;
        }
    }

    // Head of LinkedList
    private Island head;

    // 1️⃣ addIsland() - tambah ke akhir
    public void addIsland(String name) {
        Island newIsland = new Island(name);

        if (head == null) {
            head = newIsland;
            return;
        }

        Island current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newIsland;
    }

    // 2️⃣ busterCall() - hapus island tertentu
    public void busterCall(String name) {
        if (head == null) return;

        // Jika head yang dihapus
        if (head.name.equals(name)) {
            head = head.next;
            return;
        }

        Island current = head;
        while (current.next != null && !current.next.name.equals(name)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // 3️⃣ printLogbook() - tampilkan route
    public void printLogbook() {
        Island current = head;
        System.out.print("Grand Line Route: ");

        while (current != null) {
            if (current.next == null) {
                System.out.print(current.name + " (End)");
            } else {
                System.out.print(current.name + " -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // 4️⃣ isIslandOnRoute() - cek island
    public boolean isIslandOnRoute(String name) {
        Island current = head;

        while (current != null) {
            if (current.name.equals(name)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // 5️⃣ countIslands() - hitung jumlah
    public int countIslands() {
        int count = 0;
        Island current = head;

        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        OnePieceLinkedList route = new OnePieceLinkedList();

        // Tambah island
        route.addIsland("Alabasta");
        route.addIsland("Skypiea");
        route.addIsland("Water 7");
        route.addIsland("Enies Lobby");

        route.printLogbook();

        // Check island
        System.out.println("Visited Fishman Island? " + route.isIslandOnRoute("Fishman Island"));

        // Buster Call
        System.out.println("Buster Call initiated on Enies Lobby!");
        route.busterCall("Enies Lobby");

        route.printLogbook();

        // Count islands
        System.out.println("Total Islands visited: " + route.countIslands());
    }
}