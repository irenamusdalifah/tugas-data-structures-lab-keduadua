class Stack {

    Node top;

    // Menyimpan transaksi ke stack
    public void push(Node data) {

        Node baru = new Node(
                data.nomorAntrian,
                data.namaPelanggan,
                data.totalBelanja);

        baru.next = top;
        top = baru;
    }

    // Menampilkan riwayat transaksi
    public void displayStack() {

        if (top == null) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        Node temp = top;

        System.out.println("\nRiwayat Transaksi:");

        while (temp != null) {

            System.out.println(temp.nomorAntrian
                    + " | "
                    + temp.namaPelanggan
                    + " | Rp"
                    + temp.totalBelanja);

            temp = temp.next;
        }
    }
}