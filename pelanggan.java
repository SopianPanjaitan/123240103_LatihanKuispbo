public class pelanggan {

    private static int counter = 1;

    private String idPelanggan;
    private String nama;
    private String nomorMeja;

    public pelanggan(String nama, String nomorMeja) {

        this.idPelanggan = String.format("C%03d", counter++);
        this.nama = nama;
        this.nomorMeja = nomorMeja;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorMeja() {
        return nomorMeja;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }
}