class Queue {

    Node front;
    Node rear;
    int jumlah = 0;
    final int MAX = 5;

    // Menambahkan pelanggan ke antrian
    public void enqueue(String nomor, String nama, double total) {

        if (jumlah >= MAX) {
            System.out.println("Antrian penuh! Maksimal 5 pelanggan.");
            return;
        }

        Node baru = new Node(nomor, nama, total);

        if (front == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }

        jumlah++;

        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }

    // Menghapus pelanggan paling depan
    public Node dequeue() {

        if (front == null) {
            return null;
        }

        Node keluar = front;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        jumlah--;

        return keluar;
    }

    // Menampilkan isi antrian
    public void displayQueue() {

        if (front == null) {
            System.out.println("Antrian kosong.");
            return;
        }

        Node temp = front;

        System.out.println("\nDaftar Antrian:");

        while (temp != null) {

            System.out.println(temp.nomorAntrian
                    + " | "
                    + temp.namaPelanggan
                    + " | Rp"
                    + temp.totalBelanja);

            temp = temp.next;
        }

        System.out.println("Total Antrian : " + jumlah);
    }

    public boolean isEmpty() {
        return front == null;
    }
}